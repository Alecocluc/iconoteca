package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.WifiWarning24: ImageVector
    get() {
        if (_WifiWarning24 != null) {
            return _WifiWarning24!!
        }
        _WifiWarning24 = ImageVector.Builder(
            name = "WifiWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.11f to Color(0xFF8B52F4), 1f to Color(0xFFEA71EF), center = Offset(12f, 17.3f), radius = 12.4917f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.78f, 10.7f)
                curveToRelative(0.6f, 0.6f, 1.12f, 1.33f, 1.5f, 2.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.77f, 0.9f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, -10.94f, -0.02f)
                arcToRelative(1f, 1f, 0f, false, true, -1.78f, -0.9f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, 13f, -2.07f)
                close()
                moveToRelative(-2.04f, 3f)
                curveToRelative(0.46f, 0.46f, 0.83f, 1.02f, 1.1f, 1.62f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, false, -5.93f, -0.01f)
                arcToRelative(1f, 1f, 0f, true, true, -1.83f, -0.8f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, 8.49f, -1.61f)
                close()
                moveToRelative(4.68f, -5.4f)
                curveToRelative(0.5f, 0.5f, 0.99f, 1.09f, 1.4f, 1.69f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, 1.14f)
                arcToRelative(9.92f, 9.92f, 0f, false, false, -16.36f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, -1.15f)
                arcTo(11.92f, 11.92f, 0f, false, true, 20.42f, 8.3f)
                close()
                moveToRelative(-7.36f, 8.14f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(13.72f, 10.28f), end = Offset(20.94f, 24.03f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.16f, 12.83f)
                lineToRelative(-4f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.51f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.33f, -2.17f)
                lineToRelative(-4f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(16.17f, 15f), end = Offset(19.38f, 20.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 15.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _WifiWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _WifiWarning24: ImageVector? = null
