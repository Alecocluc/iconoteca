package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WifiLock20: ImageVector
    get() {
        if (_WifiLock20 != null) {
            return _WifiLock20!!
        }
        _WifiLock20 = ImageVector.Builder(
            name = "WifiLock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.83f, 7.38f)
                curveToRelative(0.41f, 0.41f, 0.8f, 0.88f, 1.13f, 1.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.82f, 0.57f)
                arcToRelative(8.61f, 8.61f, 0f, false, false, -14.2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.82f, -0.58f)
                arcToRelative(9.61f, 9.61f, 0f, false, true, 14.71f, -1.36f)
                close()
                moveTo(14.6f, 9.36f)
                curveToRelative(0.47f, 0.47f, 0.88f, 1.04f, 1.19f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0.46f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, -7.18f, -2.49f)
                curveToRelative(-0.24f, -0.27f, -0.54f, -0.5f, -0.87f, -0.67f)
                arcToRelative(6.45f, 6.45f, 0f, false, true, 7.76f, 1.05f)
                close()
                moveToRelative(-6.1f, 1.7f)
                arcToRelative(2f, 2f, 0f, false, true, 1.03f, 0.65f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, 3.29f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, -0.4f)
                arcToRelative(4.03f, 4.03f, 0f, false, false, -5.24f, -2.13f)
                verticalLineToRelative(0.08f)
                close()
                moveToRelative(1.5f, 2.35f)
                verticalLineTo(16f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, 0.96f, -2.22f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, -0.96f, -0.38f)
                close()
                moveTo(3.5f, 11f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _WifiLock20!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLock20: ImageVector? = null
