package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeTracking16: ImageVector
    get() {
        if (_EyeTracking16 != null) {
            return _EyeTracking16!!
        }
        _EyeTracking16 = ImageVector.Builder(
            name = "EyeTracking16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4f)
                close()
                moveTo(14f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                close()
                moveToRelative(-2f, 10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(12f)
                close()
                moveTo(5.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(8f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-4.69f, 0.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.65f, -0.27f)
                verticalLineToRelative(-0.01f)
                lineTo(4f, 7.62f)
                curveToRelative(0.02f, -0.06f, 0.07f, -0.14f, 0.13f, -0.24f)
                curveToRelative(0.13f, -0.2f, 0.34f, -0.48f, 0.64f, -0.76f)
                arcTo(4.6f, 4.6f, 0f, false, true, 8f, 5.5f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, 3.23f, 1.12f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, 0.8f, 1.06f)
                reflectiveCurveToRelative(0.25f, 0.45f, 0.66f, 0.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.27f, -0.65f)
                curveToRelative(-0.1f, -0.22f, 0f, 0f, 0f, 0f)
                verticalLineTo(7.3f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -0.06f, -0.13f)
                curveToRelative(-0.04f, -0.08f, -0.1f, -0.2f, -0.19f, -0.33f)
                arcToRelative(4.73f, 4.73f, 0f, false, false, -0.81f, -0.96f)
                arcTo(5.6f, 5.6f, 0f, false, false, 8f, 4.5f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, -3.9f, 1.38f)
                arcTo(4.73f, 4.73f, 0f, false, false, 3.04f, 7.3f)
                verticalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.27f, 0.65f)
                close()
            }
        }.build()
        return _EyeTracking16!!
    }

@Suppress("ObjectPropertyName")
private var _EyeTracking16: ImageVector? = null
