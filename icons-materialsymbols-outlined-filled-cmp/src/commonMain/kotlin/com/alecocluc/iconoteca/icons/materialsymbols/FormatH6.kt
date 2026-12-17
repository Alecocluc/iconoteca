package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatH6: ImageVector
    get() {
        if (_FormatH6 != null) {
            return _FormatH6!!
        }
        _FormatH6 = ImageVector.Builder(
            name = "FormatH6",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(180f, 280f)
                lineTo(180f, 450f)
                lineTo(360f, 450f)
                lineTo(360f, 280f)
                lineTo(420f, 280f)
                lineTo(420f, 680f)
                lineTo(360f, 680f)
                lineTo(360f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(600f, 680f)
                quadTo(575.25f, 680f, 557.63f, 662.37f)
                quadTo(540f, 644.75f, 540f, 620f)
                lineTo(540f, 340f)
                quadTo(540f, 315.25f, 557.63f, 297.62f)
                quadTo(575.25f, 280f, 600f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 340f)
                lineTo(600f, 340f)
                lineTo(600f, 450f)
                lineTo(780f, 450f)
                quadTo(804.75f, 450f, 822.38f, 467.62f)
                quadTo(840f, 485.25f, 840f, 510f)
                lineTo(840f, 620f)
                quadTo(840f, 644.75f, 822.38f, 662.37f)
                quadTo(804.75f, 680f, 780f, 680f)
                lineTo(600f, 680f)
                close()
                moveTo(600f, 510f)
                lineTo(600f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 510f)
                lineTo(600f, 510f)
                close()
            }
        }.build()
        return _FormatH6!!
    }

@Suppress("ObjectPropertyName")
private var _FormatH6: ImageVector? = null
