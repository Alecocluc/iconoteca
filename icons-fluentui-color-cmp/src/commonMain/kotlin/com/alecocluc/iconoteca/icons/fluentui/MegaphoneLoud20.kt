package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MegaphoneLoud20: ImageVector
    get() {
        if (_MegaphoneLoud20 != null) {
            return _MegaphoneLoud20!!
        }
        _MegaphoneLoud20 = ImageVector.Builder(
            name = "MegaphoneLoud20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF0C74A1), start = Offset(14.5f, 23.5f), end = Offset(11.49f, 16.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 15.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.08f to Color(0xFFE362F8), 0.66f to Color(0x009966FF), start = Offset(8f, 13f), end = Offset(11f, 20.5f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(6f, 15.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(2.57f, 5f), end = Offset(13.61f, 16.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.6f, 3.15f)
                arcToRelative(2f, 2f, 0f, false, true, 3.27f, -0.52f)
                lineToRelative(6.58f, 6.98f)
                arcToRelative(2f, 2f, 0f, false, true, -0.64f, 3.2f)
                lineTo(5.32f, 17.87f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.66f, -0.3f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.3f, -1.7f)
                lineToRelative(5.47f, -11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x009966FF), 0.63f to Color(0xFFE362F8), start = Offset(10f, 11f), end = Offset(17f, 22.5f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(7.6f, 3.15f)
                arcToRelative(2f, 2f, 0f, false, true, 3.27f, -0.52f)
                lineToRelative(6.58f, 6.98f)
                arcToRelative(2f, 2f, 0f, false, true, -0.64f, 3.2f)
                lineTo(5.32f, 17.87f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.66f, -0.3f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.3f, -1.7f)
                lineToRelative(5.47f, -11.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(6f, 14f), radius = 19.799f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14.71f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, -0.48f)
                lineToRelative(-0.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.42f, 0.48f)
                lineToRelative(0.5f, -1.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(6f, 14f), radius = 19.799f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18.03f, 3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(6f, 14f), radius = 19.799f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _MegaphoneLoud20!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud20: ImageVector? = null
