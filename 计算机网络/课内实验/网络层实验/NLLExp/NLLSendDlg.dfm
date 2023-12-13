object NLLSendForm: TNLLSendForm
  Left = 245
  Top = 108
  BorderStyle = bsDialog
  Caption = #32593#32476#23618#25968#25454#25163#21160#21457#36865#31383#21475
  ClientHeight = 149
  ClientWidth = 385
  Color = clBtnFace
  ParentFont = True
  OldCreateOrder = True
  Position = poScreenCenter
  PixelsPerInch = 120
  TextHeight = 16
  object Bevel1: TBevel
    Left = 10
    Top = 10
    Width = 365
    Height = 71
    Shape = bsFrame
  end
  object Label2: TLabel
    Left = 24
    Top = 32
    Width = 73
    Height = 16
    AutoSize = False
    Caption = #21457#36865#25968#25454
  end
  object OKBtn: TButton
    Left = 57
    Top = 102
    Width = 93
    Height = 30
    Caption = 'OK'
    Default = True
    ModalResult = 1
    TabOrder = 1
  end
  object CancelBtn: TButton
    Left = 172
    Top = 102
    Width = 92
    Height = 30
    Cancel = True
    Caption = 'Cancel'
    ModalResult = 2
    TabOrder = 2
  end
  object Data: TEdit
    Left = 104
    Top = 32
    Width = 257
    Height = 24
    TabOrder = 0
    Text = 'Hi , This is a samples packet!'
  end
  object Memo1: TMemo
    Left = 24
    Top = 96
    Width = 33
    Height = 41
    TabOrder = 3
    Visible = False
  end
  object Button1: TButton
    Left = 280
    Top = 103
    Width = 89
    Height = 30
    Caption = #21457#36865#25991#20214
    TabOrder = 4
    OnClick = Button1Click
  end
  object OpenDialog1: TOpenDialog
    Left = 72
    Top = 88
  end
end
