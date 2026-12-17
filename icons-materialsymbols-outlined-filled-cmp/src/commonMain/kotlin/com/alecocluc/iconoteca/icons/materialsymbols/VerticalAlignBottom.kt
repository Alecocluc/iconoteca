package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VerticalAlignBottom: ImageVector
    get() {
        if (_VerticalAlignBottom != null) {
            return _VerticalAlignBottom!!
        }
        _VerticalAlignBottom = ImageVector.Builder(
            name = "VerticalAlignBottom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(800f, 780f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(480f, 720f)
                lineTo(286f, 526f)
                lineTo(329f, 483f)
                lineTo(450f, 604f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 604f)
                lineTo(627f, 487f)
                lineTo(670f, 530f)
                lineTo(480f, 720f)
                close()
            }
        }.build()
        return _VerticalAlignBottom!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignBottom: ImageVector? = null
