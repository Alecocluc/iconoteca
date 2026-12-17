package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArrowShapeUpStack2: ImageVector
    get() {
        if (_ArrowShapeUpStack2 != null) {
            return _ArrowShapeUpStack2!!
        }
        _ArrowShapeUpStack2 = ImageVector.Builder(
            name = "ArrowShapeUpStack2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(363f, 920f)
                lineTo(363f, 796f)
                lineTo(161f, 796f)
                lineTo(481f, 453f)
                lineTo(801f, 796f)
                lineTo(598f, 796f)
                lineTo(598f, 920f)
                lineTo(363f, 920f)
                close()
                moveTo(423f, 860f)
                lineTo(538f, 860f)
                lineTo(538f, 736f)
                lineTo(662f, 736f)
                lineTo(481f, 542f)
                lineTo(300f, 736f)
                lineTo(423f, 736f)
                lineTo(423f, 860f)
                close()
                moveTo(160f, 590f)
                lineTo(481f, 246f)
                lineTo(802f, 590f)
                lineTo(718f, 590f)
                lineTo(481f, 336f)
                lineTo(244f, 590f)
                lineTo(160f, 590f)
                close()
                moveTo(161f, 383f)
                lineTo(481f, 40f)
                lineTo(801f, 383f)
                lineTo(717f, 383f)
                lineTo(481f, 130f)
                lineTo(245f, 383f)
                lineTo(161f, 383f)
                close()
                moveTo(481f, 736f)
                close()
            }
        }.build()
        return _ArrowShapeUpStack2!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShapeUpStack2: ImageVector? = null
