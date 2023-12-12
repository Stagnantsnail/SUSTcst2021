import requests
import time
from bs4 import BeautifulSoup
import matplotlib.pyplot as plt
import numpy as np

headers = {
    "User-Agent": "Mozilla/5.0(Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36 "
}
fo = open("house values.txt", "w", encoding="utf-8")
while True:
    try:
        url = 'https://www.anjuke.com/fangjia/suzhou2020/'
        r = requests.get(url, headers=headers)
        if r.status_code == 200:
            ls1 = []
            ls2 = []
            soup = BeautifulSoup(r.text, "html.parser")
            div = soup.find("div", class_="fjlist-wrap clearfix")
            lis = div.find_all('li')
            for li in lis:
                b = li.find('b')
                c = b.string[5:8]
                span = li.find('span')
                val = span.string[:5]
                fo.write(c + "\n")
                fo.write(val + "\n")
            fo.close()
        else:
            print("Error:", r.status_code)
        break

    except Exception as e:
        print("Exception:", e)
        time.sleep(10)
        continue

p = open("house values.txt", "r", encoding='utf-8')
ls = []
for line in p:
    line = line.replace("\n", "")
    ls.append(line.split(","))
p.close()

name_list = []
n = -2
for i in range(12):
    n += 2
    for j in ls[n]:
        name_list += [j]
name_list.reverse()

num_list1 = []
m = -1
for i in range(12):
    m += 2
    for j in ls[m]:
        num_list1 += [j]
        num_list1 = num_list1
num_list1.reverse()


num_list1 = np.array(num_list1)
num_list1 = num_list1.astype(np.float64).tolist()

x = name_list
y = num_list1


plt.plot(x, y, color="orangered", marker="o")
plt.xlabel("月份", fontsize=14)
plt.ylabel("房价", fontsize=14)

plt.rcParams['font.sans-serif'] = ['KaiTi']

plt.show()
