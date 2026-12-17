package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.WifiWarning20: ImageVector
    get() {
        if (_WifiWarning20 != null) {
            return _WifiWarning20!!
        }
        _WifiWarning20 = ImageVector.Builder(
            name = "WifiWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.11f to Color(0xFF8B52F4), 1f to Color(0xFFEA71EF), center = Offset(10f, 15f), radius = 11f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 6f)
                curveTo(7.2f, 6f, 4.7f, 7.28f, 3.05f, 9.28f)
                arcToRelative(1f, 1f, 0f, true, true, -1.54f, -1.27f)
                arcToRelative(10.98f, 10.98f, 0f, false, true, 16.98f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -1.54f, 1.27f)
                arcTo(8.98f, 8.98f, 0f, false, false, 10f, 6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.11f to Color(0xFF8B52F4), 1f to Color(0xFFEA71EF), center = Offset(10f, 15f), radius = 11f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 11.33f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 9.5f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, -1.22f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, -12.66f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, 1.22f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.11f to Color(0xFF8B52F4), 1f to Color(0xFFEA71EF), center = Offset(10f, 15f), radius = 11f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.49f, 13.36f)
                arcToRelative(3f, 3f, 0f, false, true, 5.02f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 1.67f, -1.1f)
                arcToRelative(5f, 5f, 0f, false, false, -8.37f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 1.68f, 1.1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.11f to Color(0xFF8B52F4), 1f to Color(0xFFEA71EF), center = Offset(10f, 15f), radius = 11f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(11.41f, 8.59f), end = Offset(17.31f, 19.84f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.6f, 10.55f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 11f, 19f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(13.16f, 11.99f), end = Offset(16.37f, 17.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 12.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _WifiWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _WifiWarning20: ImageVector? = null
