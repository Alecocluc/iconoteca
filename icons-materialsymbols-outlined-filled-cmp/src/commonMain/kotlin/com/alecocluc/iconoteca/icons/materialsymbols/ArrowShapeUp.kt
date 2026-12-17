package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowShapeUp: ImageVector
    get() {
        if (_ArrowShapeUp != null) {
            return _ArrowShapeUp!!
        }
        _ArrowShapeUp = ImageVector.Builder(
            name = "ArrowShapeUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 840f)
                lineTo(320f, 610f)
                lineTo(120f, 610f)
                lineTo(480f, 160f)
                lineTo(840f, 610f)
                lineTo(640f, 610f)
                lineTo(640f, 840f)
                lineTo(320f, 840f)
                close()
            }
        }.build()
        return _ArrowShapeUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShapeUp: ImageVector? = null
