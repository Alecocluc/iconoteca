package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WifiLock20: ImageVector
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
                moveTo(16.73f, 7.56f)
                curveToRelative(0.4f, 0.4f, 0.78f, 0.87f, 1.11f, 1.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.23f, 0.85f)
                arcTo(7.97f, 7.97f, 0f, false, false, 5.06f, 8.03f)
                arcToRelative(3f, 3f, 0f, false, false, -2.4f, 2.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.42f, -1.15f)
                arcToRelative(9.47f, 9.47f, 0f, false, true, 14.5f, -1.34f)
                close()
                moveToRelative(-5.8f, 8.08f)
                curveToRelative(-0.26f, 0.25f, -0.6f, 0.37f, -0.93f, 0.36f)
                verticalLineToRelative(-2.48f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 0.92f, 2.12f)
                close()
                moveToRelative(0.96f, -2.74f)
                arcToRelative(2.63f, 2.63f, 0f, false, false, -2.08f, -0.76f)
                arcToRelative(2f, 2f, 0f, false, false, -1.31f, -1.08f)
                verticalLineToRelative(-0.13f)
                arcToRelative(4.13f, 4.13f, 0f, false, true, 5.32f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, 0.6f)
                curveToRelative(-0.13f, -0.31f, -0.33f, -0.6f, -0.56f, -0.83f)
                close()
                moveToRelative(1.64f, -2.39f)
                arcToRelative(4.94f, 4.94f, 0f, false, false, -5.45f, -1.04f)
                arcToRelative(3.01f, 3.01f, 0f, false, false, -1.15f, -1.1f)
                arcToRelative(6.45f, 6.45f, 0f, false, true, 8.85f, 2.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.33f, 0.69f)
                arcToRelative(5.13f, 5.13f, 0f, false, false, -0.92f, -1.28f)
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
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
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
