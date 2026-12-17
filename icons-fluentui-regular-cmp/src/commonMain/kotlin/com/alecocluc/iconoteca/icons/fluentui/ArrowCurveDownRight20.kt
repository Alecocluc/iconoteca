package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCurveDownRight20: ImageVector
    get() {
        if (_ArrowCurveDownRight20 != null) {
            return _ArrowCurveDownRight20!!
        }
        _ArrowCurveDownRight20 = ImageVector.Builder(
            name = "ArrowCurveDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.74f, 2.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.52f, -0.86f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, 2.88f, 3.03f)
                curveToRelative(0.6f, 1.28f, 0.86f, 2.86f, 0.86f, 4.9f)
                verticalLineToRelative(6.3f)
                lineToRelative(3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 16.29f)
                verticalLineTo(10f)
                curveToRelative(0f, -1.96f, -0.25f, -3.38f, -0.76f, -4.47f)
                arcToRelative(5.96f, 5.96f, 0f, false, false, -2.5f, -2.6f)
                close()
            }
        }.build()
        return _ArrowCurveDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownRight20: ImageVector? = null
