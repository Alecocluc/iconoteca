package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowShapeUp: ImageVector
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
                moveTo(320f, 810f)
                lineTo(320f, 610f)
                lineTo(167f, 610f)
                quadTo(153f, 610f, 146.5f, 597f)
                quadTo(140f, 584f, 149f, 573f)
                lineTo(457f, 189f)
                quadTo(466f, 178f, 480f, 178f)
                quadTo(494f, 178f, 503f, 189f)
                lineTo(811f, 573f)
                quadTo(820f, 584f, 813.5f, 597f)
                quadTo(807f, 610f, 793f, 610f)
                lineTo(640f, 610f)
                lineTo(640f, 810f)
                quadTo(640f, 823f, 631.5f, 831.5f)
                quadTo(623f, 840f, 610f, 840f)
                lineTo(350f, 840f)
                quadTo(337f, 840f, 328.5f, 831.5f)
                quadTo(320f, 823f, 320f, 810f)
                close()
            }
        }.build()
        return _ArrowShapeUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShapeUp: ImageVector? = null
