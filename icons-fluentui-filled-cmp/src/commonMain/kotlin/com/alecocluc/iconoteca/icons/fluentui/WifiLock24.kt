package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WifiLock24: ImageVector
    get() {
        if (_WifiLock24 != null) {
            return _WifiLock24!!
        }
        _WifiLock24 = ImageVector.Builder(
            name = "WifiLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.78f, 10.7f)
                curveToRelative(0.6f, 0.6f, 1.12f, 1.33f, 1.5f, 2.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.77f, 0.9f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, -8.17f, -2.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.77f, -1.28f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, 10.21f, 1.04f)
                close()
                moveToRelative(-12.8f, -0.99f)
                arcToRelative(8.3f, 8.3f, 0f, false, false, -0.26f, 0.27f)
                curveToRelative(-0.6f, 0.36f, -1.08f, 0.88f, -1.38f, 1.51f)
                arcTo(1f, 1f, 0f, false, true, 2.18f, 10f)
                arcToRelative(11.92f, 11.92f, 0f, false, true, 19.64f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, 1.14f)
                arcToRelative(9.92f, 9.92f, 0f, false, false, -15.2f, -1.41f)
                close()
                moveToRelative(10.76f, 3.99f)
                curveToRelative(0.46f, 0.46f, 0.83f, 1.02f, 1.1f, 1.62f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, false, -3.37f, -1.93f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 13.05f)
                verticalLineTo(13f)
                curveToRelative(0f, -0.14f, 0f, -0.28f, -0.02f, -0.41f)
                curveToRelative(1.9f, -0.82f, 4.2f, -0.45f, 5.76f, 1.11f)
                close()
                moveToRelative(-2.68f, 2.74f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12f, 19f)
                verticalLineToRelative(-3f)
                curveToRelative(0.38f, 0f, 0.77f, 0.15f, 1.06f, 0.44f)
                close()
                moveTo(4f, 14f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 20.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _WifiLock24!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLock24: ImageVector? = null
