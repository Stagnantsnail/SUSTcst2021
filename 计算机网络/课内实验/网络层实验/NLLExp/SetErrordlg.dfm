object ErrorForm: TErrorForm
  Left = 269
  Top = 234
  BorderStyle = bsDialog
  Caption = #35774#32622#35823#30721#29575
  ClientHeight = 107
  ClientWidth = 217
  Color = clBtnFace
  Font.Charset = DEFAULT_CHARSET
  Font.Color = clWindowText
  Font.Height = -14
  Font.Name = 'MS Sans Serif'
  Font.Style = []
  OldCreateOrder = True
  Position = poScreenCenter
  PixelsPerInch = 120
  TextHeight = 16
  object OKButton: TButton
    Left = 65
    Top = 62
    Width = 92
    Height = 30
    Caption = #30830#23450
    Default = True
    ModalResult = 1
    TabOrder = 1
  end
  object Edit1: TEdit
    Left = 40
    Top = 24
    Width = 145
    Height = 24
    TabOrder = 0
    Text = '0'
    OnKeyPress = Edit1KeyPress
  end
end
