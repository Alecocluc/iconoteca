package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WrapText: ImageVector
    get() {
        if (_WrapText != null) {
            return _WrapText!!
        }
        _WrapText = ImageVector.Builder(
            name = "WrapText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(579f, 830f)
                lineTo(440f, 690f)
                lineTo(579f, 549f)
                lineTo(621f, 592f)
                lineTo(554f, 661f)
                lineTo(695f, 661f)
                quadTo(730f, 661f, 755f, 635.5f)
                quadTo(780f, 610f, 780f, 575f)
                quadTo(780f, 540f, 755f, 515f)
                quadTo(730f, 490f, 695f, 490f)
                lineTo(160f, 490f)
                lineTo(160f, 430f)
                lineTo(695f, 430f)
                quadTo(755f, 430f, 797.5f, 472.5f)
                quadTo(840f, 515f, 840f, 575f)
                quadTo(840f, 635f, 797.5f, 678f)
                quadTo(755f, 721f, 695f, 721f)
                lineTo(554f, 721f)
                lineTo(621f, 787f)
                lineTo(579f, 830f)
                close()
                moveTo(160f, 721f)
                lineTo(160f, 661f)
                lineTo(360f, 661f)
                lineTo(360f, 721f)
                lineTo(160f, 721f)
                close()
                moveTo(160f, 260f)
                lineTo(160f, 200f)
                lineTo(800f, 200f)
                lineTo(800f, 260f)
                lineTo(160f, 260f)
                close()
            }
        }.build()
        return _WrapText!!
    }

@Suppress("ObjectPropertyName")
private var _WrapText: ImageVector? = null
