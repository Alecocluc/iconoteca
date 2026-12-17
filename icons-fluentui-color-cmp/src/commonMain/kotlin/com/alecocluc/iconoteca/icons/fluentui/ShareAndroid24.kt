package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareAndroid24: ImageVector
    get() {
        if (_ShareAndroid24 != null) {
            return _ShareAndroid24!!
        }
        _ShareAndroid24 = ImageVector.Builder(
            name = "ShareAndroid24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(4.99f, 5.35f), end = Offset(10.03f, 18.76f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.63f, 5.35f)
                lineToRelative(0.74f, 1.3f)
                lineTo(8.01f, 12f)
                lineToRelative(9.36f, 5.35f)
                lineToRelative(-0.74f, 1.3f)
                lineTo(4.99f, 12f)
                lineToRelative(11.64f, -6.65f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(17.0001f, 17.9947f), radius = 4.717f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.63f, 5.35f)
                lineToRelative(0.74f, 1.3f)
                lineTo(8.01f, 12f)
                lineToRelative(9.36f, 5.35f)
                lineToRelative(-0.74f, 1.3f)
                lineTo(4.99f, 12f)
                lineToRelative(11.64f, -6.65f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(6.5f, 12f), radius = 4.5f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.63f, 5.35f)
                lineToRelative(0.74f, 1.3f)
                lineTo(8.01f, 12f)
                lineToRelative(9.36f, 5.35f)
                lineToRelative(-0.74f, 1.3f)
                lineTo(4.99f, 12f)
                lineToRelative(11.64f, -6.65f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(17f, 6f), radius = 4.5976f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.63f, 5.35f)
                lineToRelative(0.74f, 1.3f)
                lineTo(8.01f, 12f)
                lineToRelative(9.36f, 5.35f)
                lineToRelative(-0.74f, 1.3f)
                lineTo(4.99f, 12f)
                lineToRelative(11.64f, -6.65f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(9.27f, 6.7f), radius = 18.9298f, tileMode = TileMode.Clamp),
            ) {
                moveTo(20.5f, 18f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(-1.23f, 0.7f), radius = 18.9298f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(9.27f, -5.3f), radius = 18.9298f, tileMode = TileMode.Clamp),
            ) {
                moveTo(20.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
        }.build()
        return _ShareAndroid24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid24: ImageVector? = null
