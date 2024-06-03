from scapy.all import ARP, Ether, srp, sniff
from scapy.layers.inet import IP, TCP

# 获取局域网内的主机MAC地址
def get_mac(ip):
    arp_request = ARP(pdst=ip)
    broadcast = Ether(dst="ff:ff:ff:ff:ff:ff")
    arp_request_broadcast = broadcast/arp_request
    answered_list = srp(arp_request_broadcast, timeout=1, verbose=False)[0]
    return answered_list[0][1].hwsrc

# 捕获并分析数据包
def packet_callback(packet):
    if packet.haslayer(IP):
        ip_src = packet[IP].src
        ip_dst = packet[IP].dst
        proto = packet[IP].proto
        packet_length = len(packet)
        
        if packet.haslayer(TCP):
            tcp_src_port = packet[TCP].sport
            tcp_dst_port = packet[TCP].dport
            print(f"IP Source: {ip_src}, IP Destination: {ip_dst}, Protocol: {proto}, TCP Source Port: {tcp_src_port}, TCP Destination Port: {tcp_dst_port}, Packet Length: {packet_length}")
        else:
            print(f"IP Source: {ip_src}, IP Destination: {ip_dst}, Protocol: {proto}, Packet Length: {packet_length}")

# 设置网卡为混合模式
import os
os.system("sudo ifconfig eth0 promisc")

# 捕获数据包
print("Start sniffing...")
sniff(prn=packet_callback, store=0)
