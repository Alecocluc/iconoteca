package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCurveDownLeft16: ImageVector
    get() {
        if (_ArrowCurveDownLeft16 != null) {
            return _ArrowCurveDownLeft16!!
        }
        _ArrowCurveDownLeft16 = ImageVector.Builder(
            name = "ArrowCurveDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.93f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.18f, 0.68f)
                curveTo(8.2f, 3.38f, 8f, 6f, 8f, 8f)
                verticalLineToRelative(5.3f)
                lineToRelative(2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(7f, 13.29f)
                verticalLineTo(8f)
                curveToRelative(0f, -2f, 0.19f, -5.18f, 3.25f, -6.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.18f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft16: ImageVector? = null
