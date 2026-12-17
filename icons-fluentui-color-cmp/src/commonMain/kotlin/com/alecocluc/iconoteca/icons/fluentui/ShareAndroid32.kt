package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareAndroid32: ImageVector
    get() {
        if (_ShareAndroid32 != null) {
            return _ShareAndroid32!!
        }
        _ShareAndroid32 = ImageVector.Builder(
            name = "ShareAndroid32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(5.26f, 8.11f), end = Offset(10.79f, 25.68f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(21.05f, 8.1f)
                lineToRelative(0.9f, 1.8f)
                lineTo(9.74f, 16f)
                lineToRelative(14.2f, 7.1f)
                lineToRelative(-0.89f, 1.8f)
                lineTo(5.26f, 16f)
                lineToRelative(15.8f, -7.9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(24.4948f, 24.503f), radius = 6.9462f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(21.05f, 8.1f)
                lineToRelative(0.9f, 1.8f)
                lineTo(9.74f, 16f)
                lineToRelative(14.2f, 7.1f)
                lineToRelative(-0.89f, 1.8f)
                lineTo(5.26f, 16f)
                lineToRelative(15.8f, -7.9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(7.5f, 16f), radius = 6f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(21.05f, 8.1f)
                lineToRelative(0.9f, 1.8f)
                lineTo(9.74f, 16f)
                lineToRelative(14.2f, 7.1f)
                lineToRelative(-0.89f, 1.8f)
                lineTo(5.26f, 16f)
                lineToRelative(15.8f, -7.9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(24.5099f, 7.4902f), radius = 6.265f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(21.05f, 8.1f)
                lineToRelative(0.9f, 1.8f)
                lineTo(9.74f, 16f)
                lineToRelative(14.2f, 7.1f)
                lineToRelative(-0.89f, 1.8f)
                lineTo(5.26f, 16f)
                lineToRelative(15.8f, -7.9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(14.5693f, 9.9703f), radius = 24.3384f, tileMode = TileMode.Clamp),
            ) {
                moveTo(29f, 24.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(-2.4389f, 1.4661f), radius = 24.3384f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(14.5693f, -7.0298f), radius = 24.3384f, tileMode = TileMode.Clamp),
            ) {
                moveTo(29f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
        }.build()
        return _ShareAndroid32!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid32: ImageVector? = null
