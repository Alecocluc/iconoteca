package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CubeArrowCurveDown20: ImageVector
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
                moveToRelative(6.4f, 0.89f)
                lineToRelative(-0.9f, 0.9f)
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
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.71f)
                close()
                moveTo(2f, 9.73f)
                curveToRelative(0.3f, 0.26f, 0.64f, 0.48f, 1f, 0.66f)
                verticalLineToRelative(3.42f)
                curveToRelative(0f, 0.2f, 0.13f, 0.39f, 0.32f, 0.46f)
                lineToRelative(5.75f, 2.3f)
                curveToRelative(0.6f, 0.24f, 1.26f, 0.24f, 1.86f, 0f)
                lineToRelative(5.76f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.31f, -0.46f)
                verticalLineTo(6.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, -0.46f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.4f, -0.12f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.6f, -1.06f)
                curveToRelative(0.46f, -0.01f, 0.93f, 0.07f, 1.37f, 0.25f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.57f, 0.23f, 0.94f, 0.78f, 0.94f, 1.4f)
                verticalLineToRelative(7.63f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, 1.39f)
                lineToRelative(-5.76f, 2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.6f, 0f)
                lineToRelative(-5.76f, -2.3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 13.8f)
                verticalLineTo(9.74f)
                close()
                moveToRelative(8.54f, -2.02f)
                arcTo(5.5f, 5.5f, 0f, false, true, 9.5f, 9.27f)
                verticalLineToRelative(4.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.82f)
                lineToRelative(4.2f, -1.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.91f)
                lineTo(10.54f, 7.7f)
                close()
            }
        }.build()
        return _CubeArrowCurveDown20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeArrowCurveDown20: ImageVector? = null
