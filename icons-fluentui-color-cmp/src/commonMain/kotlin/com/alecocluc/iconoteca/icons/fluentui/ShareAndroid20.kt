package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareAndroid20: ImageVector
    get() {
        if (_ShareAndroid20 != null) {
            return _ShareAndroid20!!
        }
        _ShareAndroid20 = ImageVector.Builder(
            name = "ShareAndroid20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(3.82f, 5.33f), end = Offset(7.05f, 15.64f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.16f, 5.33f)
                lineToRelative(0.68f, 1.34f)
                lineTo(7.18f, 10f)
                lineToRelative(7.66f, 3.83f)
                lineToRelative(-0.68f, 1.34f)
                lineTo(3.82f, 10f)
                lineToRelative(9.34f, -4.67f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(13f, 14.18f), radius = 3.0815f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.16f, 5.33f)
                lineToRelative(0.68f, 1.34f)
                lineTo(7.18f, 10f)
                lineToRelative(7.66f, 3.83f)
                lineToRelative(-0.68f, 1.34f)
                lineTo(3.82f, 10f)
                lineToRelative(9.34f, -4.67f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(5.55f, 9.99f), radius = 3.727f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.16f, 5.33f)
                lineToRelative(0.68f, 1.34f)
                lineTo(7.18f, 10f)
                lineToRelative(7.66f, 3.83f)
                lineToRelative(-0.68f, 1.34f)
                lineTo(3.82f, 10f)
                lineToRelative(9.34f, -4.67f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(14.06f, 5.27f), radius = 3.8204f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.16f, 5.33f)
                lineToRelative(0.68f, 1.34f)
                lineTo(7.18f, 10f)
                lineToRelative(7.66f, 3.83f)
                lineToRelative(-0.68f, 1.34f)
                lineTo(3.82f, 10f)
                lineToRelative(9.34f, -4.67f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(8.9809f, 6.4286f), radius = 13.5213f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 14.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(-0.0244f, 1.9282f), radius = 13.5213f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.53f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(8.9831f, -2.5758f), radius = 13.5213f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
        }.build()
        return _ShareAndroid20!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid20: ImageVector? = null
