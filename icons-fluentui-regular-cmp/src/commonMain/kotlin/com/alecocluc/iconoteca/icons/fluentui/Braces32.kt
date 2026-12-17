package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Braces32: ImageVector
    get() {
        if (_Braces32 != null) {
            return _Braces32!!
        }
        _Braces32 = ImageVector.Builder(
            name = "Braces32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 7.5f)
                verticalLineToRelative(5.2f)
                curveToRelative(0f, 0.58f, -0.02f, 0.92f, -0.19f, 1.24f)
                curveToRelative(-0.16f, 0.29f, -0.54f, 0.71f, -1.65f, 1.12f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.88f)
                curveToRelative(1.1f, 0.4f, 1.47f, 0.82f, 1.63f, 1.15f)
                curveToRelative(0.2f, 0.4f, 0.21f, 0.91f, 0.21f, 1.83f)
                verticalLineToRelative(4.58f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 28f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 24.5f)
                verticalLineToRelative(-4.67f)
                curveToRelative(0f, -0.79f, 0f, -1.74f, -0.41f, -2.6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.6f, 16f)
                curveToRelative(0.42f, -0.33f, 0.73f, -0.7f, 0.96f, -1.11f)
                curveToRelative(0.43f, -0.8f, 0.43f, -1.62f, 0.43f, -2.15f)
                verticalLineTo(7.5f)
                curveTo(8f, 6.67f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(13f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, true, 26f, 7.5f)
                verticalLineToRelative(5.2f)
                curveToRelative(0f, 0.58f, 0.02f, 0.92f, 0.19f, 1.24f)
                curveToRelative(0.16f, 0.29f, 0.54f, 0.71f, 1.65f, 1.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.88f)
                curveToRelative(-1.1f, 0.4f, -1.47f, 0.82f, -1.63f, 1.15f)
                curveToRelative(-0.2f, 0.4f, -0.21f, 0.91f, -0.21f, 1.83f)
                verticalLineToRelative(4.58f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4.67f)
                curveToRelative(0f, -0.79f, 0f, -1.74f, 0.41f, -2.6f)
                curveToRelative(0.23f, -0.47f, 0.55f, -0.88f, 0.98f, -1.22f)
                curveToRelative(-0.42f, -0.33f, -0.73f, -0.7f, -0.96f, -1.11f)
                arcToRelative(4.28f, 4.28f, 0f, false, true, -0.43f, -2.15f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _Braces32!!
    }

@Suppress("ObjectPropertyName")
private var _Braces32: ImageVector? = null
