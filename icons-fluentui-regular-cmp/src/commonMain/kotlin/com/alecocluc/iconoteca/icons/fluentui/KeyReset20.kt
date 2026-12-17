package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyReset20: ImageVector
    get() {
        if (_KeyReset20 != null) {
            return _KeyReset20!!
        }
        _KeyReset20 = ImageVector.Builder(
            name = "KeyReset20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-7f, 0.5f)
                curveTo(7f, 4.42f, 9.42f, 2f, 12.5f, 2f)
                reflectiveCurveTo(18f, 4.42f, 18f, 7.5f)
                curveToRelative(0f, 1f, -0.26f, 1.93f, -0.7f, 2.74f)
                arcToRelative(4.99f, 4.99f, 0f, false, false, -0.83f, -0.59f)
                curveToRelative(0.34f, -0.63f, 0.53f, -1.37f, 0.53f, -2.15f)
                curveTo(17f, 4.98f, 15.02f, 3f, 12.5f, 3f)
                arcToRelative(4.45f, 4.45f, 0f, false, false, -4.4f, 5.46f)
                curveToRelative(0.1f, 0.52f, 0.02f, 1.13f, -0.41f, 1.56f)
                lineToRelative(-4.54f, 4.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                verticalLineToRelative(1.59f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 14f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 16.5f)
                verticalLineToRelative(-1.59f)
                curveToRelative(0f, -0.4f, 0.16f, -0.78f, 0.44f, -1.06f)
                lineToRelative(4.54f, -4.54f)
                curveToRelative(0.13f, -0.13f, 0.2f, -0.37f, 0.14f, -0.64f)
                arcTo(5.62f, 5.62f, 0f, false, true, 7f, 7.5f)
                close()
                moveToRelative(4.85f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 11f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, true, true, -3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4f, -4f)
                horizontalLineToRelative(-3.3f)
                lineToRelative(1.15f, -1.15f)
                close()
            }
        }.build()
        return _KeyReset20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyReset20: ImageVector? = null
