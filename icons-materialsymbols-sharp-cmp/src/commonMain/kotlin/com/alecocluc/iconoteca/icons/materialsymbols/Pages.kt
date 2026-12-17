package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Pages: ImageVector
    get() {
        if (_Pages != null) {
            return _Pages!!
        }
        _Pages = ImageVector.Builder(
            name = "Pages",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
                moveTo(363f, 650f)
                lineTo(480f, 579f)
                lineTo(597f, 650f)
                lineTo(566f, 517f)
                lineTo(670f, 427f)
                lineTo(533f, 416f)
                lineTo(480f, 290f)
                lineTo(427f, 416f)
                lineTo(290f, 427f)
                lineTo(394f, 517f)
                lineTo(363f, 650f)
                close()
            }
        }.build()
        return _Pages!!
    }

@Suppress("ObjectPropertyName")
private var _Pages: ImageVector? = null
