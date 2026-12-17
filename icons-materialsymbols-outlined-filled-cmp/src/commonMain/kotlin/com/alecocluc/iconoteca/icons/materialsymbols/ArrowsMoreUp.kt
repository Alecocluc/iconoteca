package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowsMoreUp: ImageVector
    get() {
        if (_ArrowsMoreUp != null) {
            return _ArrowsMoreUp!!
        }
        _ArrowsMoreUp = ImageVector.Builder(
            name = "ArrowsMoreUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 760f)
                lineTo(480f, 400f)
                lineTo(120f, 400f)
                lineTo(120f, 340f)
                lineTo(540f, 340f)
                lineTo(540f, 760f)
                lineTo(480f, 760f)
                close()
                moveTo(700f, 540f)
                lineTo(700f, 180f)
                lineTo(340f, 180f)
                lineTo(340f, 120f)
                lineTo(760f, 120f)
                lineTo(760f, 540f)
                lineTo(700f, 540f)
                close()
            }
        }.build()
        return _ArrowsMoreUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMoreUp: ImageVector? = null
