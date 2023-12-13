object ErrorForm: TErrorForm
  Left = 269
  Top = 234
  BorderStyle = bsDialog
  Caption = #35774#32622#35823#30721#29575
  ClientHeight = 127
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
    Top = 86
    Width = 92
    Height = 30
    Caption = #30830#23450
    Default = True
    ModalResult = 1
    TabOrder = 0
  end
  object Edit1: TEdit
    Left = 40
    Top = 48
    Width = 145
    Height = 24
    TabOrder = 1
  end
  object ErrorMaskEdit: TMaskEdit
    Left = 40
    Top = 8
    Width = 137
    Height = 24
    EditMask = '00000;1;_'
    MaxLength = 5
    TabOrder = 2
    Text = '     '
  end
end
