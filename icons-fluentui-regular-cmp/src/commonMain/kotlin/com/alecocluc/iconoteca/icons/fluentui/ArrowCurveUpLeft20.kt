package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCurveUpLeft20: ImageVector
    get() {
        if (_ArrowCurveUpLeft20 != null) {
            return _ArrowCurveUpLeft20!!
        }
        _ArrowCurveUpLeft20 = ImageVector.Builder(
            name = "ArrowCurveUpLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.85f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(4f, -4f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 3.71f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.96f, 0.25f, 3.38f, 0.76f, 4.47f)
                arcToRelative(5.96f, 5.96f, 0f, false, false, 2.5f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, 0.86f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, -2.88f, -3.03f)
                curveTo(9.26f, 13.62f, 9f, 12.04f, 9f, 10f)
                verticalLineTo(3.7f)
                lineTo(5.85f, 6.86f)
                close()
            }
        }.build()
        return _ArrowCurveUpLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveUpLeft20: ImageVector? = null
