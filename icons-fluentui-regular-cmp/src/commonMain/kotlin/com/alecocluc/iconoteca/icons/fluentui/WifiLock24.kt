package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WifiLock24: ImageVector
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
                moveTo(17.74f, 10.75f)
                curveToRelative(0.6f, 0.6f, 1.1f, 1.3f, 1.5f, 2.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, 0.68f)
                arcToRelative(6.56f, 6.56f, 0f, false, false, -8.85f, -2.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.4f, -0.9f)
                arcToRelative(8.07f, 8.07f, 0f, false, true, 10.1f, 1.05f)
                close()
                moveToRelative(-2.1f, 3.07f)
                curveToRelative(0.45f, 0.45f, 0.82f, 1f, 1.07f, 1.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.37f, 0.6f)
                arcToRelative(3.59f, 3.59f, 0f, false, false, -3.93f, -2.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.41f, -0.83f)
                verticalLineToRelative(-0.29f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, 5.64f, 1.06f)
                close()
                moveToRelative(4.8f, -5.54f)
                curveToRelative(0.52f, 0.5f, 1f, 1.09f, 1.42f, 1.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.24f, 0.85f)
                arcToRelative(10.45f, 10.45f, 0f, false, false, -17.23f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.23f, -0.86f)
                arcToRelative(11.95f, 11.95f, 0f, false, true, 18.29f, -1.69f)
                close()
                moveToRelative(-7.38f, 8.16f)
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
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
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
