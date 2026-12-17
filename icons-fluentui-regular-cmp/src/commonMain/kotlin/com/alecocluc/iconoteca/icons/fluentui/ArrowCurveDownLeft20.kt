package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCurveDownLeft20: ImageVector
    get() {
        if (_ArrowCurveDownLeft20 != null) {
            return _ArrowCurveDownLeft20!!
        }
        _ArrowCurveDownLeft20 = ImageVector.Builder(
            name = "ArrowCurveDownLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.26f, 2.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.52f, -0.86f)
                arcTo(6.95f, 6.95f, 0f, false, false, 9.86f, 5.1f)
                curveTo(9.26f, 6.38f, 9f, 7.96f, 9f, 10f)
                verticalLineToRelative(6.3f)
                lineToRelative(-3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(4f, 4f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 16.29f)
                verticalLineTo(10f)
                curveToRelative(0f, -1.96f, 0.25f, -3.38f, 0.76f, -4.47f)
                arcToRelative(5.96f, 5.96f, 0f, false, true, 2.5f, -2.6f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft20: ImageVector? = null
