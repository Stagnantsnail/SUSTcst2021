object SetLocalForm: TSetLocalForm
  Left = 227
  Top = 108
  BorderStyle = bsDialog
  Caption = #37197#32622#26412#26426#22320#22336
  ClientHeight = 120
  ClientWidth = 473
  Color = clBtnFace
  ParentFont = True
  OldCreateOrder = True
  Position = poScreenCenter
  OnShow = FormShow
  PixelsPerInch = 120
  TextHeight = 16
  object Bevel1: TBevel
    Left = 10
    Top = 10
    Width = 346
    Height = 95
    Shape = bsFrame
  end
  object OKBtn: TButton
    Left = 369
    Top = 10
    Width = 93
    Height = 31
    Caption = #30830#23450
    Default = True
    ModalResult = 1
    TabOrder = 0
    OnClick = OKBtnClick
  end
  object CancelBtn: TButton
    Left = 369
    Top = 47
    Width = 93
    Height = 31
    Cancel = True
    Caption = #21462#28040
    ModalResult = 2
    TabOrder = 1
  end
  object Memo1: TMemo
    Left = 16
    Top = 16
    Width = 329
    Height = 73
    Font.Charset = ANSI_CHARSET
    Font.Color = clWindowText
    Font.Height = -15
    Font.Name = 'Times New Roman'
    Font.Style = []
    Lines.Strings = (
      '888         #'#26412#26426#22320#22336)
    ParentFont = False
    TabOrder = 2
    WantTabs = True
    WordWrap = False
  end
end
