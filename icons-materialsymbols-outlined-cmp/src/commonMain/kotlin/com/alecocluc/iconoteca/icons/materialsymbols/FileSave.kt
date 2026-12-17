package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FileSave: ImageVector
    get() {
        if (_FileSave != null) {
            return _FileSave!!
        }
        _FileSave = ImageVector.Builder(
            name = "FileSave",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 836f)
                lineTo(876f, 690f)
                lineTo(834f, 648f)
                lineTo(760f, 722f)
                lineTo(760f, 541f)
                lineTo(700f, 541f)
                lineTo(700f, 722f)
                lineTo(626f, 648f)
                lineTo(584f, 690f)
                lineTo(730f, 836f)
                close()
                moveTo(580f, 960f)
                lineTo(580f, 900f)
                lineTo(880f, 900f)
                lineTo(880f, 960f)
                lineTo(580f, 960f)
                close()
                moveTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(526f, 80f)
                lineTo(760f, 314f)
                lineTo(760f, 481f)
                lineTo(700f, 481f)
                lineTo(700f, 340f)
                lineTo(500f, 340f)
                lineTo(500f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 740f)
                lineTo(520f, 740f)
                lineTo(520f, 800f)
                lineTo(220f, 800f)
                close()
                moveTo(220f, 740f)
                lineTo(220f, 140f)
                lineTo(220f, 740f)
                close()
            }
        }.build()
        return _FileSave!!
    }

@Suppress("ObjectPropertyName")
private var _FileSave: ImageVector? = null
