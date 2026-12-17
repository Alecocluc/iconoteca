package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BezierCurveSquare20: ImageVector
    get() {
        if (_BezierCurveSquare20 != null) {
            return _BezierCurveSquare20!!
        }
        _BezierCurveSquare20 = ImageVector.Builder(
            name = "BezierCurveSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(11f, 9.92f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.86f, -0.88f)
                arcToRelative(5.42f, 5.42f, 0f, false, true, -1.3f, -2.2f)
                lineToRelative(-0.28f, -0.87f)
                lineToRelative(-0.13f, -0.41f)
                arcToRelative(8.91f, 8.91f, 0f, false, false, -0.47f, -1.19f)
                curveToRelative(-0.18f, -0.36f, -0.41f, -0.7f, -0.74f, -0.96f)
                curveTo(10.9f, 6.14f, 10.48f, 6f, 10f, 6f)
                reflectiveCurveToRelative(-0.89f, 0.14f, -1.22f, 0.4f)
                curveToRelative(-0.33f, 0.26f, -0.56f, 0.6f, -0.74f, 0.97f)
                curveToRelative(-0.18f, 0.36f, -0.33f, 0.78f, -0.47f, 1.19f)
                lineToRelative(-0.13f, 0.4f)
                curveToRelative(-0.09f, 0.3f, -0.18f, 0.58f, -0.29f, 0.87f)
                curveToRelative(-0.3f, 0.86f, -0.67f, 1.64f, -1.29f, 2.21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.86f, 0.88f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7.92f)
                close()
                moveTo(4f, 13.93f)
                arcToRelative(4.55f, 4.55f, 0f, false, false, 2.54f, -1.16f)
                curveToRelative(0.8f, -0.74f, 1.24f, -1.7f, 1.56f, -2.6f)
                lineToRelative(0.3f, -0.92f)
                lineToRelative(0.12f, -0.38f)
                curveToRelative(0.14f, -0.4f, 0.27f, -0.76f, 0.41f, -1.05f)
                curveToRelative(0.15f, -0.3f, 0.3f, -0.5f, 0.46f, -0.63f)
                curveToRelative(0.16f, -0.12f, 0.34f, -0.19f, 0.61f, -0.19f)
                curveToRelative(0.27f, 0f, 0.45f, 0.07f, 0.6f, 0.2f)
                curveToRelative(0.17f, 0.12f, 0.32f, 0.32f, 0.47f, 0.62f)
                arcToRelative(8f, 8f, 0f, false, true, 0.4f, 1.05f)
                lineToRelative(0.13f, 0.38f)
                lineToRelative(0.3f, 0.92f)
                curveToRelative(0.32f, 0.9f, 0.76f, 1.86f, 1.56f, 2.6f)
                curveToRelative(0.63f, 0.59f, 1.45f, 1f, 2.54f, 1.16f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1.07f)
                close()
            }
        }.build()
        return _BezierCurveSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurveSquare20: ImageVector? = null
