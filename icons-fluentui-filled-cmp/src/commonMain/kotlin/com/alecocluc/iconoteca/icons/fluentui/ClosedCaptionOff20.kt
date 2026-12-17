package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClosedCaptionOff20: ImageVector
    get() {
        if (_ClosedCaptionOff20 != null) {
            return _ClosedCaptionOff20!!
        }
        _ClosedCaptionOff20 = ImageVector.Builder(
            name = "ClosedCaptionOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.48f, 1.48f)
                arcTo(3f, 3f, 0f, false, false, 2f, 7f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(10f)
                lineToRelative(0.28f, -0.01f)
                lineToRelative(1.87f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.48f, -1.48f)
                lineToRelative(-3.7f, -3.7f)
                lineToRelative(-1.05f, -1.05f)
                lineTo(10.5f, 9.8f)
                lineTo(8.94f, 8.23f)
                lineTo(7.77f, 7.06f)
                lineTo(4.72f, 4.01f)
                lineTo(2.85f, 2.15f)
                close()
                moveToRelative(4.46f, 5.87f)
                curveToRelative(-0.16f, 0f, -0.31f, 0.04f, -0.46f, 0.11f)
                curveTo(6.44f, 8.34f, 6f, 8.9f, 6f, 10f)
                reflectiveCurveToRelative(0.44f, 1.66f, 0.85f, 1.87f)
                curveToRelative(0.43f, 0.21f, 0.95f, 0.13f, 1.3f, -0.22f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                curveToRelative(-0.65f, 0.65f, -1.63f, 0.82f, -2.45f, 0.41f)
                curveTo(5.56f, 12.34f, 5f, 11.39f, 5f, 10f)
                curveToRelative(0f, -1.39f, 0.56f, -2.34f, 1.4f, -2.76f)
                lineToRelative(0.1f, -0.04f)
                lineToRelative(0.81f, 0.82f)
                close()
                moveToRelative(3.42f, 0.59f)
                lineTo(6.13f, 4f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.8f, -0.31f, 1.52f, -0.82f, 2.06f)
                lineToRelative(-5.64f, -5.64f)
                curveToRelative(0.13f, -0.73f, 0.48f, -1.12f, 0.8f, -1.29f)
                curveToRelative(0.44f, -0.21f, 0.96f, -0.13f, 1.3f, 0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                arcToRelative(2.12f, 2.12f, 0f, false, false, -2.45f, -0.41f)
                curveToRelative(-0.52f, 0.26f, -0.93f, 0.72f, -1.17f, 1.37f)
                close()
            }
        }.build()
        return _ClosedCaptionOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionOff20: ImageVector? = null
