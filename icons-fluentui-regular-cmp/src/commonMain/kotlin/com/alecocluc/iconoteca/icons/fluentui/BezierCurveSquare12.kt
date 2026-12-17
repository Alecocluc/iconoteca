package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BezierCurveSquare12: ImageVector
    get() {
        if (_BezierCurveSquare12 != null) {
            return _BezierCurveSquare12!!
        }
        _BezierCurveSquare12 = ImageVector.Builder(
            name = "BezierCurveSquare12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 5.97f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.03f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, -1.77f, -0.91f)
                arcToRelative(5.4f, 5.4f, 0f, false, true, -1.01f, -1.9f)
                lineToRelative(-0.2f, -0.56f)
                arcToRelative(7.65f, 7.65f, 0f, false, false, -0.41f, -1.09f)
                curveTo(6.41f, 4.11f, 6.22f, 4f, 6f, 4f)
                curveToRelative(-0.22f, 0f, -0.4f, 0.11f, -0.61f, 0.51f)
                curveToRelative(-0.16f, 0.3f, -0.28f, 0.66f, -0.41f, 1.09f)
                lineToRelative(-0.2f, 0.57f)
                arcToRelative(5.4f, 5.4f, 0f, false, true, -1.01f, 1.89f)
                curveToRelative(-0.44f, 0.47f, -1.01f, 0.8f, -1.77f, 0.9f)
                close()
                moveToRelative(8f, -1.01f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.96f)
                curveToRelative(0.46f, -0.1f, 0.78f, -0.3f, 1.03f, -0.58f)
                curveToRelative(0.36f, -0.39f, 0.6f, -0.93f, 0.81f, -1.55f)
                lineTo(4f, 5.36f)
                curveToRelative(0.15f, -0.45f, 0.3f, -0.93f, 0.5f, -1.3f)
                curveTo(4.78f, 3.5f, 5.22f, 3f, 6f, 3f)
                reflectiveCurveToRelative(1.22f, 0.51f, 1.5f, 1.05f)
                curveToRelative(0.2f, 0.38f, 0.35f, 0.86f, 0.5f, 1.31f)
                lineToRelative(0.16f, 0.47f)
                curveToRelative(0.22f, 0.62f, 0.45f, 1.16f, 0.81f, 1.55f)
                curveToRelative(0.25f, 0.28f, 0.57f, 0.49f, 1.03f, 0.58f)
                close()
            }
        }.build()
        return _BezierCurveSquare12!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurveSquare12: ImageVector? = null
