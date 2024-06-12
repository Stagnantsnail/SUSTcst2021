#include <stdio.h>
#include <stdlib.h>

// 定义页面结构
typedef struct {
    int page_number;
    int referenced;  // 用于NUR算法
} Page;

// 定义内存结构
typedef struct {
    int capacity;
    int size;
    Page *pages;
} Memory;

// 初始化内存
Memory initMemory(int capacity) {
    Memory mem;
    mem.capacity = capacity;
    mem.size = 0;
    mem.pages = (Page *)malloc(capacity * sizeof(Page));

    // 初始化页面
    for (int i = 0; i < capacity; ++i) {
        mem.pages[i].page_number = -1;
        mem.pages[i].referenced = 0;
    }

    return mem;
}

// 页面是否在内存中
int isInMemory(Memory *mem, int page_number) {
    for (int i = 0; i < mem->size; ++i) {
        if (mem->pages[i].page_number == page_number) {
            // 更新引用信息
            mem->pages[i].referenced = 1;
            return 1;  // 页面在内存中
        }
    }
    return 0;  // 页面不在内存中
}

// 插入页面到内存
void insertPage(Memory *mem, int page_number) {
    // FIFO算法
    if (mem->size < mem->capacity) {
        mem->pages[mem->size].page_number = page_number;
        mem->pages[mem->size].referenced = 1;  // 修正的代码
        mem->size++;
    } else {
        // 移出最先进入的页面
        for (int i = 0; i < mem->capacity - 1; ++i) {
            mem->pages[i] = mem->pages[i + 1];
        }
        // 插入新页面
        mem->pages[mem->capacity - 1].page_number = page_number;
        mem->pages[mem->capacity - 1].referenced = 1;  // 修正的代码
    }
}

// 更新页面引用信息（NUR算法）
void updateReferenceInfo(Memory *mem, int page_number) {
    for (int i = 0; i < mem->size; ++i) {
        if (mem->pages[i].page_number == page_number) {
            mem->pages[i].referenced = 1;  // 页面被引用过
            break;
        }
    }
}

// 页面置换（LRU算法）
void replacePageLRU(Memory *mem, int page_number) {
    int least_recently_used_index = 0;
    for (int i = 1; i < mem->size; ++i) {
        if (mem->pages[i].referenced < mem->pages[least_recently_used_index].referenced) {
            least_recently_used_index = i;
        }
    }
    mem->pages[least_recently_used_index].page_number = page_number;
    mem->pages[least_recently_used_index].referenced = 1;  // 添加这行代码
}

// 页面置换（NUR算法）
void replacePageNUR(Memory *mem, int page_number) {
    for (int i = 0; i < mem->size; ++i) {
        if (mem->pages[i].referenced == 0) {
            mem->pages[i].page_number = page_number;
            mem->pages[i].referenced = 1;  // 添加这行代码
            return;
        }
    }
    // 如果所有页面都被引用过，选择第一个页面进行替换
    mem->pages[0].page_number = page_number;
    mem->pages[0].referenced = 1;  // 添加这行代码
}

// 计算访问命中率
float calculateHitRate(int total_accesses, int page_faults) {
    return 1.0 - ((float)page_faults / total_accesses);
}

int main() {
    // 设置虚拟存储区大小和访问序列
    int virtual_memory_size = 5;
    int access_sequence[] = {1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5};

    // 初始化内存
    Memory fifo_memory = initMemory(virtual_memory_size);
    Memory lru_memory = initMemory(virtual_memory_size);
    Memory nur_memory = initMemory(virtual_memory_size);

    // 模拟页面访问
    int page_faults_fifo = 0;
    int page_faults_lru = 0;
    int page_faults_nur = 0;

    for (int i = 0; i < sizeof(access_sequence) / sizeof(access_sequence[0]); ++i) {
        int page_number = access_sequence[i];

        // FIFO算法
        if (!isInMemory(&fifo_memory, page_number)) {
            insertPage(&fifo_memory, page_number);
            page_faults_fifo++;
        }

        // LRU算法
        if (!isInMemory(&lru_memory, page_number)) {
            replacePageLRU(&lru_memory, page_number);
            page_faults_lru++;
        } else {
            updateReferenceInfo(&lru_memory, page_number);
        }

        // NUR算法
        if (!isInMemory(&nur_memory, page_number)) {
            replacePageNUR(&nur_memory, page_number);
            page_faults_nur++;
        } else {
            updateReferenceInfo(&nur_memory, page_number);
        }
    }

    // 输出结果
    printf("FIFO算法命中率: %.2f\n", calculateHitRate(sizeof(access_sequence) / sizeof(access_sequence[0]), page_faults_fifo));
    printf("LRU算法命中率: %.2f\n", calculateHitRate(sizeof(access_sequence) / sizeof(access_sequence[0]), page_faults_lru));
    printf("NUR算法命中率: %.2f\n", calculateHitRate(sizeof(access_sequence) / sizeof(access_sequence[0]), page_faults_nur));

    // 释放内存
    free(fifo_memory.pages);
    free(lru_memory.pages);
    free(nur_memory.pages);

    return 0;
}

