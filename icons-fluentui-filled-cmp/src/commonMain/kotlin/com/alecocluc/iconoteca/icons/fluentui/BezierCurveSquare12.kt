package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BezierCurveSquare12: ImageVector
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
                verticalLineToRelative(5f)
                curveToRelative(-0.88f, 0f, -1.44f, -0.27f, -1.85f, -0.65f)
                curveToRelative(-0.41f, -0.39f, -0.7f, -0.93f, -0.94f, -1.54f)
                lineToRelative(-0.23f, -0.61f)
                lineToRelative(-0.1f, -0.3f)
                curveToRelative(-0.12f, -0.29f, -0.23f, -0.59f, -0.38f, -0.85f)
                curveTo(7.22f, 3.5f, 6.78f, 3f, 6f, 3f)
                reflectiveCurveToRelative(-1.22f, 0.51f, -1.5f, 1.05f)
                arcToRelative(7.22f, 7.22f, 0f, false, false, -0.48f, 1.15f)
                lineToRelative(-0.23f, 0.61f)
                curveToRelative(-0.25f, 0.61f, -0.53f, 1.15f, -0.94f, 1.54f)
                curveToRelative(-0.4f, 0.38f, -0.97f, 0.65f, -1.85f, 0.65f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -2.53f, -0.92f)
                arcToRelative(5.16f, 5.16f, 0f, false, true, -1.18f, -1.9f)
                arcToRelative(23.7f, 23.7f, 0f, false, true, -0.25f, -0.65f)
                lineToRelative(-0.1f, -0.27f)
                curveToRelative(-0.11f, -0.3f, -0.21f, -0.54f, -0.32f, -0.74f)
                curveTo(6.4f, 4.12f, 6.22f, 4f, 6f, 4f)
                curveToRelative(-0.22f, 0f, -0.4f, 0.11f, -0.62f, 0.52f)
                arcToRelative(6.29f, 6.29f, 0f, false, false, -0.42f, 1f)
                curveToRelative(-0.07f, 0.22f, -0.16f, 0.44f, -0.25f, 0.67f)
                curveToRelative(-0.25f, 0.64f, -0.6f, 1.35f, -1.18f, 1.9f)
                curveTo(2.93f, 8.64f, 2.12f, 9f, 1f, 9f)
                close()
            }
        }.build()
        return _BezierCurveSquare12!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurveSquare12: ImageVector? = null
