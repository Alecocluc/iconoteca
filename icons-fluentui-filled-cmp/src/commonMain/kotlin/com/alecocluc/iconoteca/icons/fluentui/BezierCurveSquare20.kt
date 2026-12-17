package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BezierCurveSquare20: ImageVector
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
                verticalLineToRelative(8f)
                curveToRelative(1.4f, 0f, 2.26f, -0.4f, 2.86f, -0.96f)
                curveToRelative(0.62f, -0.57f, 0.99f, -1.35f, 1.3f, -2.2f)
                lineToRelative(0.28f, -0.87f)
                lineToRelative(0.13f, -0.41f)
                curveToRelative(0.14f, -0.41f, 0.29f, -0.83f, 0.47f, -1.19f)
                reflectiveCurveToRelative(0.41f, -0.7f, 0.74f, -0.96f)
                curveTo(9.1f, 6.14f, 9.52f, 6f, 10f, 6f)
                reflectiveCurveToRelative(0.89f, 0.14f, 1.22f, 0.4f)
                curveToRelative(0.33f, 0.26f, 0.56f, 0.6f, 0.74f, 0.97f)
                curveToRelative(0.18f, 0.36f, 0.33f, 0.78f, 0.47f, 1.19f)
                lineToRelative(0.13f, 0.4f)
                curveToRelative(0.09f, 0.3f, 0.18f, 0.58f, 0.29f, 0.87f)
                curveToRelative(0.3f, 0.86f, 0.67f, 1.64f, 1.29f, 2.21f)
                curveToRelative(0.6f, 0.56f, 1.47f, 0.96f, 2.86f, 0.96f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 11f)
                curveToRelative(-1.6f, 0f, -2.74f, -0.47f, -3.54f, -1.23f)
                arcToRelative(6.39f, 6.39f, 0f, false, true, -1.56f, -2.6f)
                lineToRelative(-0.3f, -0.92f)
                lineToRelative(-0.12f, -0.38f)
                arcToRelative(8f, 8f, 0f, false, false, -0.41f, -1.05f)
                curveToRelative(-0.15f, -0.3f, -0.3f, -0.5f, -0.46f, -0.63f)
                arcTo(0.93f, 0.93f, 0f, false, false, 10f, 7f)
                arcToRelative(0.93f, 0.93f, 0f, false, false, -0.6f, 0.2f)
                curveToRelative(-0.17f, 0.12f, -0.32f, 0.32f, -0.47f, 0.62f)
                curveToRelative(-0.14f, 0.3f, -0.27f, 0.64f, -0.4f, 1.05f)
                lineToRelative(-0.13f, 0.38f)
                lineToRelative(-0.3f, 0.92f)
                curveToRelative(-0.32f, 0.9f, -0.76f, 1.86f, -1.56f, 2.6f)
                arcTo(4.95f, 4.95f, 0f, false, true, 3f, 14f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _BezierCurveSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurveSquare20: ImageVector? = null
