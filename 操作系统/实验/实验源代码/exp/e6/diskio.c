#include <stdio.h>
#include <stdlib.h>
#include <fcntl.h>
#include <unistd.h>

typedef struct {
    int fileDescriptor;
} Disk;

// 函数：初始化物理磁盘
Disk physicalDisk(char driveLetter) {
    char path[20];
    sprintf(path, "/dev/sd%c", driveLetter);

    int fileDescriptor = open(path, O_RDONLY);
    if (fileDescriptor < 0) {
        perror("打开磁盘时出错");
        exit(EXIT_FAILURE);
    }

    Disk disk;
    disk.fileDescriptor = fileDescriptor;

    return disk;
}

// 函数：从磁盘读取指定扇区的信息
int sectorRead(Disk theDisk, unsigned logicalSectorNumber, char *buffer) {
    off_t offset = logicalSectorNumber * 512; // 假设扇区大小为512字节
    lseek(theDisk.fileDescriptor, offset, SEEK_SET);
    return read(theDisk.fileDescriptor, buffer, 512); // 读取512字节
}

// 函数：将指定扇区的信息输出到stdout
void sectorDump(Disk theDisk, int logicalSectorNumber) {
    char buffer[512];
    int bytesRead = sectorRead(theDisk, logicalSectorNumber, buffer);

    if (bytesRead < 0) {
        perror("读取扇区时出错");
        exit(EXIT_FAILURE);
    }

    printf("扇区 %d 转储:\n", logicalSectorNumber);

    for (int i = 0; i < 512; i++) {
        if (i % 16 == 0) {
            printf("\n%08x: ", i);
        }
        printf("%02x ", (unsigned char)buffer[i]);
    }
    printf("\n");
}

int main() {
    Disk disk = physicalDisk('a'); // 假设驱动器字母为 'a'

    // 例子：转储扇区0
    sectorDump(disk, 0);

    close(disk.fileDescriptor);

    return 0;
}
