package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatH3: ImageVector
    get() {
        if (_FormatH3 != null) {
            return _FormatH3!!
        }
        _FormatH3 = ImageVector.Builder(
            name = "FormatH3",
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
                moveTo(540f, 680f)
                lineTo(540f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 510f)
                lineTo(620f, 510f)
                lineTo(620f, 450f)
                lineTo(780f, 450f)
                lineTo(780f, 340f)
                lineTo(540f, 340f)
                lineTo(540f, 280f)
                lineTo(780f, 280f)
                quadTo(805f, 280f, 822.5f, 297.62f)
                quadTo(840f, 315.25f, 840f, 340f)
                lineTo(840f, 620f)
                quadTo(840f, 644.75f, 822.38f, 662.37f)
                quadTo(804.75f, 680f, 780f, 680f)
                lineTo(540f, 680f)
                close()
            }
        }.build()
        return _FormatH3!!
    }

@Suppress("ObjectPropertyName")
private var _FormatH3: ImageVector? = null
