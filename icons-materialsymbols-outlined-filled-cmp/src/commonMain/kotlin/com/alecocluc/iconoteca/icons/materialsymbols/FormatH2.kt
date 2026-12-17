package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatH2: ImageVector
    get() {
        if (_FormatH2 != null) {
            return _FormatH2!!
        }
        _FormatH2 = ImageVector.Builder(
            name = "FormatH2",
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
                lineTo(540f, 510f)
                quadTo(540f, 485.25f, 557.63f, 467.62f)
                quadTo(575.25f, 450f, 600f, 450f)
                lineTo(780f, 450f)
                lineTo(780f, 340f)
                lineTo(540f, 340f)
                lineTo(540f, 280f)
                lineTo(780f, 280f)
                quadTo(805f, 280f, 822.5f, 297.62f)
                quadTo(840f, 315.25f, 840f, 340f)
                lineTo(840f, 450f)
                quadTo(840f, 474.75f, 822.38f, 492.37f)
                quadTo(804.75f, 510f, 780f, 510f)
                lineTo(600f, 510f)
                lineTo(600f, 620f)
                lineTo(840f, 620f)
                lineTo(840f, 680f)
                lineTo(540f, 680f)
                close()
            }
        }.build()
        return _FormatH2!!
    }

@Suppress("ObjectPropertyName")
private var _FormatH2: ImageVector? = null
