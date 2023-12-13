object SetPortDlg: TSetPortDlg
  Left = 192
  Top = 124
  Width = 217
  Height = 263
  ActiveControl = Button1
  Caption = 'COM'#31471#21475#35774#32622
  Color = clBtnFace
  Font.Charset = DEFAULT_CHARSET
  Font.Color = clWindowText
  Font.Height = -13
  Font.Name = 'MS Sans Serif'
  Font.Style = []
  OldCreateOrder = False
  PixelsPerInch = 120
  TextHeight = 16
  object Label1: TLabel
    Left = 22
    Top = 17
    Width = 88
    Height = 16
    AutoSize = False
    Caption = #31471'     '#21475
    Font.Charset = DEFAULT_CHARSET
    Font.Color = clWindowText
    Font.Height = -15
    Font.Name = 'MS Sans Serif'
    Font.Style = []
    ParentFont = False
  end
  object Label2: TLabel
    Left = 22
    Top = 18
    Width = 84
    Height = 16
    AutoSize = False
    Caption = #27874#29305#29575
    Font.Charset = DEFAULT_CHARSET
    Font.Color = clWindowText
    Font.Height = -10
    Font.Name = 'MS Sans Serif'
    Font.Style = []
    ParentFont = False
  end
  object Label3: TLabel
    Left = 22
    Top = 98
    Width = 84
    Height = 16
    AutoSize = False
    Caption = #25968#25454#20301
    Font.Charset = DEFAULT_CHARSET
    Font.Color = clWindowText
    Font.Height = -15
    Font.Name = 'MS Sans Serif'
    Font.Style = []
    ParentFont = False
  end
  object Label4: TLabel
    Left = 22
    Top = 58
    Width = 88
    Height = 16
    AutoSize = False
    Caption = #26657'     '#39564
    Font.Charset = DEFAULT_CHARSET
    Font.Color = clWindowText
    Font.Height = -15
    Font.Name = 'MS Sans Serif'
    Font.Style = []
    ParentFont = False
  end
  object Label5: TLabel
    Left = 22
    Top = 138
    Width = 84
    Height = 16
    AutoSize = False
    Caption = #20572#27490#20301
    Font.Charset = DEFAULT_CHARSET
    Font.Color = clWindowText
    Font.Height = -15
    Font.Name = 'MS Sans Serif'
    Font.Style = []
    ParentFont = False
  end
  object strPort: TComboBox
    Left = 110
    Top = 17
    Width = 72
    Height = 24
    Style = csDropDownList
    ItemHeight = 16
    ItemIndex = 0
    TabOrder = 0
    Text = 'COM1'
    Items.Strings = (
      'COM1'
      'COM2'
      'COM3'
      'COM4')
  end
  object strBaudRate: TComboBox
    Left = 110
    Top = 18
    Width = 72
    Height = 24
    Style = csDropDownList
    ItemHeight = 16
    ItemIndex = 5
    TabOrder = 1
    Text = '9600'
    Items.Strings = (
      '300'
      '600'
      '1200'
      '2400'
      '4800'
      '9600'
      '19200'
      '38400')
  end
  object strParity: TComboBox
    Left = 110
    Top = 58
    Width = 72
    Height = 24
    Style = csDropDownList
    ItemHeight = 16
    ItemIndex = 0
    TabOrder = 2
    Text = #26080'NON'
    Items.Strings = (
      #26080'NON'
      #22855'ODD'
      #20598'EVEN')
  end
  object strDataBits: TComboBox
    Left = 110
    Top = 98
    Width = 48
    Height = 24
    Style = csDropDownList
    ItemHeight = 16
    ItemIndex = 0
    TabOrder = 3
    Text = '8'
    Items.Strings = (
      '8'
      '6'
      '7')
  end
  object Button1: TButton
    Left = 23
    Top = 178
    Width = 66
    Height = 33
    Caption = 'OK'
    ModalResult = 1
    TabOrder = 4
  end
  object strStopBits: TComboBox
    Left = 110
    Top = 138
    Width = 48
    Height = 24
    Style = csDropDownList
    ItemHeight = 16
    ItemIndex = 0
    TabOrder = 5
    Text = '1'
    Items.Strings = (
      '1'
      '2')
  end
  object Button2: TButton
    Left = 112
    Top = 178
    Width = 64
    Height = 33
    Caption = 'Cancel'
    ModalResult = 2
    TabOrder = 6
  end
end
