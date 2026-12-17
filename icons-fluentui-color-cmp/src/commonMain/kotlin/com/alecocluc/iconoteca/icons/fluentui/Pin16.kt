package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Pin16: ImageVector
    get() {
        if (_Pin16 != null) {
            return _Pin16!!
        }
        _Pin16 = ImageVector.Builder(
            name = "Pin16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.11f to Color(0xFF7B7BFF), 0.56f to Color(0xFF102784), start = Offset(3.13f, 12.87f), end = Offset(8.99f, 8.2f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(6.53f, 10.53f)
                lineToRelative(-3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.25f, -3.25f)
                lineToRelative(1.06f, 1.06f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(2.91f, 4.16f), end = Offset(10.84f, 12.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.06f, 2.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.39f, 0.35f)
                lineTo(5.65f, 6.59f)
                lineToRelative(-2.8f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, 0.82f)
                lineToRelative(5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, -0.2f)
                lineToRelative(0.94f, -2.8f)
                lineToRelative(3.78f, -2.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.35f, -2.38f)
                lineToRelative(-3.48f, -3.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFE362F8), 1f to Color(0x009966FF), center = Offset(11.3698f, 11.2273f), radius = 5.1074f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(10.06f, 2.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.39f, 0.35f)
                lineTo(5.65f, 6.59f)
                lineToRelative(-2.8f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, 0.82f)
                lineToRelative(5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, -0.2f)
                lineToRelative(0.94f, -2.8f)
                lineToRelative(3.78f, -2.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.35f, -2.38f)
                lineToRelative(-3.48f, -3.5f)
                close()
            }
        }.build()
        return _Pin16!!
    }

@Suppress("ObjectPropertyName")
private var _Pin16: ImageVector? = null
