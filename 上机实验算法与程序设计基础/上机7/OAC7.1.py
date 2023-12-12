import jieba
def capitalize(fo):
    slist=[]
    for line in fo:
        llist=jieba.lcut(line)
        for i in range(len(llist)):
            if llist[i] not in {'format','input','if','for','int','print','split','or','else','in','and'}:
                llist[i]=llist[i].upper()
        slist.append(llist)
    return slist
def main():
    fo=open('20home.py','rt',encoding='utf-8')
    slist=[]
    slist=capitalize(fo)
    fo.close()
    fw=open("20home1.py",'wt',encoding='utf-8')
    for item in slist:
        fw.write( ''.join(item))
    fw.close()
main()
