object MainForm: TMainForm
  Left = 208
  Top = 122
  Width = 376
  Height = 301
  Caption = #32593#32476#21407#29702#23454#39564#19977'      '#32593#32476#23618#23454#39564
  Color = clAppWorkSpace
  Font.Charset = DEFAULT_CHARSET
  Font.Color = clBlack
  Font.Height = -14
  Font.Name = 'Default'
  Font.Style = []
  FormStyle = fsMDIForm
  Menu = MainMenu1
  OldCreateOrder = False
  Position = poDefault
  WindowMenu = Window1
  OnClose = FormClose
  OnResize = FormResize
  OnShow = FormActivate
  PixelsPerInch = 120
  TextHeight = 16
  object StatusBar: TStatusBar
    Left = 0
    Top = 234
    Width = 368
    Height = 19
    AutoHint = True
    Panels = <>
    SimplePanel = True
  end
  object ToolBar1: TToolBar
    Left = 0
    Top = 0
    Width = 368
    Height = 30
    Anchors = [akTop, akRight]
    ButtonHeight = 24
    Caption = 'ToolBar1'
    Color = clBtnFace
    EdgeOuter = esNone
    ParentColor = False
    TabOrder = 1
    object Label1: TLabel
      Left = 0
      Top = 2
      Width = 137
      Height = 24
      Alignment = taRightJustify
      AutoSize = False
      BiDiMode = bdRightToLeftNoAlign
      Caption = #30446#26631#20027#26426#22320#22336
      Font.Charset = DEFAULT_CHARSET
      Font.Color = clBlack
      Font.Height = -17
      Font.Name = 'MS Sans Serif'
      Font.Style = []
      ParentBiDiMode = False
      ParentFont = False
    end
    object HostAddr: TEdit
      Left = 137
      Top = 2
      Width = 162
      Height = 24
      TabOrder = 0
      Text = '555'
    end
  end
  object MainMenu1: TMainMenu
    Left = 40
    Top = 208
    object File1: TMenuItem
      Caption = #25991#20214'[&F]'
      GroupIndex = 1
      object NLLSend: TMenuItem
        Caption = 'NLL'#25163#21160#21457#36865
        Hint = #32593#32476#23618#25163#21160#21457#36865
        OnClick = NLLSendClick
      end
      object N2: TMenuItem
        Caption = '-'
      end
      object FileExitItem: TMenuItem
        Action = FileExit1
      end
    end
    object N3: TMenuItem
      Caption = #37197#32622
      GroupIndex = 1
      object SetError: TMenuItem
        Caption = #35823'  '#30721'  '#29575
        OnClick = SetErrorClick
      end
      object SetRoute: TMenuItem
        Caption = #36335#30001#34920
        OnClick = SetRouteClick
      end
      object SetLocal: TMenuItem
        Caption = #26412#26426#22320#22336
        OnClick = SetLocalClick
      end
    end
    object Window1: TMenuItem
      Caption = #31383#21475'[&W]'
      GroupIndex = 1
      object WindowCascadeItem: TMenuItem
        Action = WindowCascade1
        Caption = #23618#21472'[&C]'
        Hint = #23618#21472
      end
      object WindowTileItem: TMenuItem
        Action = WindowTileHorizontal1
        Caption = #22402#30452#24179#36741'[&H]'
        Hint = 'Tile '#22402#30452#24179#36741
      end
      object WindowTileItem2: TMenuItem
        Action = WindowTileVertical1
        Caption = #27700#24179#24179#36741'[&V]'
        Hint = #27700#24179#24179#36741
      end
    end
    object Help1: TMenuItem
      Caption = #24110#21161'[&H]'
      GroupIndex = 1
      object HelpAboutItem: TMenuItem
        Action = HelpAbout1
        Caption = #20851#20110'[&A]...'
        Hint = 'About|'#26174#31034#36719#20214#29256#26412#21450#29256#26435#20449#24687'...'
      end
    end
  end
  object ActionList1: TActionList
    Left = 72
    Top = 200
    object WindowCascade1: TWindowCascade
      Category = 'Window'
      Caption = '&Cascade'
      Hint = 'Cascade'
      ImageIndex = 17
    end
    object WindowTileHorizontal1: TWindowTileHorizontal
      Category = 'Window'
      Caption = 'Tile &Horizontally'
      Hint = 'Tile Horizontally'
      ImageIndex = 15
    end
    object WindowTileVertical1: TWindowTileVertical
      Category = 'Window'
      Caption = 'Tile &Vertically'
      Hint = 'Tile Vertically'
      ImageIndex = 16
    end
    object HelpAbout1: TAction
      Category = 'Help'
      Caption = '&About...'
      Hint = 
        'About|Displays program information, version number, and copyrigh' +
        't'
      OnExecute = HelpAbout1Execute
    end
    object FileExit1: TFileExit
      Category = 'File'
      Caption = 'E&xit'
      Hint = 'Exit|Quits the application'
      ImageIndex = 43
    end
  end
  object OutTimer: TTimer
    Enabled = False
    OnTimer = OutTimerTimer
    Left = 192
    Top = 64
  end
end
