import csv
header = ['姓名','成绩']
rows = [{'姓名':'王小明','成绩':'78'},{'姓名':'李华','成绩':'79'}]
with open('OAC7.2.csv','a',encoding='utf-8',newline='') as f:
    writer = csv.DictWriter(f, header)
    writer.writeheader()
    writer.writerows(rows)
