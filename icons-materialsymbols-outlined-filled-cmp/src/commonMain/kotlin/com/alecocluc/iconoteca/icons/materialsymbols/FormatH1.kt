package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatH1: ImageVector
    get() {
        if (_FormatH1 != null) {
            return _FormatH1!!
        }
        _FormatH1 = ImageVector.Builder(
            name = "FormatH1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 680f)
                lineTo(200f, 280f)
                lineTo(260f, 280f)
                lineTo(260f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 280f)
                lineTo(500f, 280f)
                lineTo(500f, 680f)
                lineTo(440f, 680f)
                lineTo(440f, 510f)
                lineTo(260f, 510f)
                lineTo(260f, 680f)
                lineTo(200f, 680f)
                close()
                moveTo(700f, 680f)
                lineTo(700f, 340f)
                lineTo(620f, 340f)
                lineTo(620f, 280f)
                lineTo(760f, 280f)
                lineTo(760f, 680f)
                lineTo(700f, 680f)
                close()
            }
        }.build()
        return _FormatH1!!
    }

@Suppress("ObjectPropertyName")
private var _FormatH1: ImageVector? = null
