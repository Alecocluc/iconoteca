package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeArrowCurveDown20: ImageVector
    get() {
        if (_CubeArrowCurveDown20 != null) {
            return _CubeArrowCurveDown20!!
        }
        _CubeArrowCurveDown20 = ImageVector.Builder(
            name = "CubeArrowCurveDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(6.4f, 0.9f)
                lineToRelative(-0.9f, 0.89f)
                verticalLineTo(5.74f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3.75f, 3f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.74f)
                verticalLineTo(7.3f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.75f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineTo(8.12f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                close()
                moveToRelative(3.6f, -0.9f)
                curveToRelative(0f, 0.78f, -0.16f, 1.53f, -0.46f, 2.2f)
                lineToRelative(3.76f, -1.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.91f)
                lineToRelative(-4.2f, 1.87f)
                verticalLineToRelative(4.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9.27f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -7.5f, 0.46f)
                verticalLineToRelative(4.08f)
                curveToRelative(0f, 0.61f, 0.37f, 1.16f, 0.94f, 1.39f)
                lineToRelative(5.76f, 2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.6f, 0f)
                lineToRelative(5.76f, -2.3f)
                curveToRelative(0.57f, -0.23f, 0.94f, -0.78f, 0.94f, -1.4f)
                verticalLineTo(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.94f, -1.39f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.38f, -0.25f)
                arcTo(5.47f, 5.47f, 0f, false, true, 11f, 5.5f)
                close()
            }
        }.build()
        return _CubeArrowCurveDown20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeArrowCurveDown20: ImageVector? = null
