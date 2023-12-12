'''
本程序功能说明：
1、使用计算机声卡的MIDI功能演奏钢琴音符。
2、由于使用了pygame库，需要先安装pygame，具体方法：在命令提示符窗口中输入命令：
   pip install pygame -i https://pypi.tuna.tsinghua.edu.cn/simple
'''
import pygame
import pygame.midi
from time import sleep

GRAND_PIANO = 0
instrument = GRAND_PIANO   # 钢琴

pygame.init()
pygame.midi.init()
port = pygame.midi.get_default_output_id()
midi_out = pygame.midi.Output(port, 0)
midi_out.set_instrument(instrument)

for tone in range(40, 90, 1):
    midi_out.note_on(tone, 127)
    sleep(.25)
    midi_out.note_off(tone, 127)
    sleep(.25)

del midi_out
pygame.midi.quit()
