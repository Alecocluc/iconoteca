package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareAndroid16: ImageVector
    get() {
        if (_ShareAndroid16 != null) {
            return _ShareAndroid16!!
        }
        _ShareAndroid16 = ImageVector.Builder(
            name = "ShareAndroid16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(2.88f, 4.05f), end = Offset(5.59f, 12.24f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.78f, 4.05f)
                lineToRelative(0.44f, 0.9f)
                lineTo(5.12f, 8f)
                lineToRelative(6.1f, 3.05f)
                lineToRelative(-0.44f, 0.9f)
                lineTo(2.88f, 8f)
                lineToRelative(7.9f, -3.95f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(12f, 12f), radius = 2.9155f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.78f, 4.05f)
                lineToRelative(0.44f, 0.9f)
                lineTo(5.12f, 8f)
                lineToRelative(6.1f, 3.05f)
                lineToRelative(-0.44f, 0.9f)
                lineTo(2.88f, 8f)
                lineToRelative(7.9f, -3.95f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(4f, 8f), radius = 2.5f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.78f, 4.05f)
                lineToRelative(0.44f, 0.9f)
                lineTo(5.12f, 8f)
                lineToRelative(6.1f, 3.05f)
                lineToRelative(-0.44f, 0.9f)
                lineTo(2.88f, 8f)
                lineToRelative(7.9f, -3.95f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(12f, 4f), radius = 2.9155f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.78f, 4.05f)
                lineToRelative(0.44f, 0.9f)
                lineTo(5.12f, 8f)
                lineToRelative(6.1f, 3.05f)
                lineToRelative(-0.44f, 0.9f)
                lineTo(2.88f, 8f)
                lineToRelative(7.9f, -3.95f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(7.5767f, 5.5471f), radius = 10.8171f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(-0.414f, 1.5393f), radius = 10.8171f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(7.5787f, -2.4567f), radius = 10.8171f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _ShareAndroid16!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid16: ImageVector? = null
