package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VerticalAlignTop: ImageVector
    get() {
        if (_VerticalAlignTop != null) {
            return _VerticalAlignTop!!
        }
        _VerticalAlignTop = ImageVector.Builder(
            name = "VerticalAlignTop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 180f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 180f)
                lineTo(160f, 180f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 356f)
                lineTo(329f, 477f)
                lineTo(286f, 434f)
                lineTo(480f, 240f)
                lineTo(670f, 430f)
                lineTo(627f, 473f)
                lineTo(510f, 356f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _VerticalAlignTop!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignTop: ImageVector? = null
