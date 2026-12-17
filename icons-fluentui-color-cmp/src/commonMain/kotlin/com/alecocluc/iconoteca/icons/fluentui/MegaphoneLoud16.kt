package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MegaphoneLoud16: ImageVector
    get() {
        if (_MegaphoneLoud16 != null) {
            return _MegaphoneLoud16!!
        }
        _MegaphoneLoud16 = ImageVector.Builder(
            name = "MegaphoneLoud16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF0C74A1), start = Offset(12.29f, 18.86f), end = Offset(9.7f, 12.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 12f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.08f to Color(0xFFE362F8), 0.66f to Color(0x009966FF), start = Offset(6.71f, 9.86f), end = Offset(9.29f, 16.28f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(5f, 12f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(2.43f, 4.25f), end = Offset(10.71f, 12.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.81f, 13.6f)
                curveToRelative(0.41f, 0.4f, 1.03f, 0.51f, 1.56f, 0.28f)
                lineToRelative(8.8f, -3.9f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, 0.42f, -2.26f)
                lineTo(8.26f, 2.41f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -2.27f, 0.43f)
                lineToRelative(-3.87f, 8.8f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, 0.29f, 1.55f)
                lineToRelative(0.4f, 0.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x009966FF), 0.63f to Color(0xFFE362F8), start = Offset(8f, 8.75f), end = Offset(13.25f, 17.37f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(2.81f, 13.6f)
                curveToRelative(0.41f, 0.4f, 1.03f, 0.51f, 1.56f, 0.28f)
                lineToRelative(8.8f, -3.9f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, 0.42f, -2.26f)
                lineTo(8.26f, 2.41f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -2.27f, 0.43f)
                lineToRelative(-3.87f, 8.8f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, 0.29f, 1.55f)
                lineToRelative(0.4f, 0.4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(4.8014f, 11.1915f), radius = 15.2297f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.87f, 1.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, 0.61f)
                lineToRelative(-0.25f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.97f, -0.24f)
                lineToRelative(0.24f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.61f, -0.37f)
                close()
                moveToRelative(2.98f, 1.14f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(14.5f, 5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _MegaphoneLoud16!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud16: ImageVector? = null
