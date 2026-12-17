package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MegaphoneLoud28: ImageVector
    get() {
        if (_MegaphoneLoud28 != null) {
            return _MegaphoneLoud28!!
        }
        _MegaphoneLoud28 = ImageVector.Builder(
            name = "MegaphoneLoud28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF0C74A1), start = Offset(20.93f, 31.79f), end = Offset(17.05f, 22.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 21.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.08f to Color(0xFFE362F8), 0.66f to Color(0x009966FF), start = Offset(12.57f, 18.29f), end = Offset(16.43f, 27.93f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(10f, 21.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(3.75f, 7.94f), end = Offset(18.24f, 22.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 24.2f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.17f, 0.5f)
                lineToRelative(14.31f, -7.15f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.71f, -4.4f)
                lineToRelative(-8.34f, -8.34f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -4.4f, 0.71f)
                lineTo(3.29f, 19.83f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3.81f, 23f)
                lineTo(5f, 24.2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x009966FF), 0.63f to Color(0xFFE362F8), start = Offset(13.5f, 15.81f), end = Offset(22.69f, 30.9f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(5f, 24.2f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.17f, 0.5f)
                lineToRelative(14.31f, -7.15f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.71f, -4.4f)
                lineToRelative(-8.34f, -8.34f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -4.4f, 0.71f)
                lineTo(3.29f, 19.83f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3.81f, 23f)
                lineTo(5f, 24.2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(8.15f, 19.86f), radius = 27.4241f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.53f, 4.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.44f, 0.38f)
                lineToRelative(0.65f, -2.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.45f, -0.39f)
                lineToRelative(-0.64f, 2.42f)
                close()
                moveToRelative(7.25f, -1.25f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(22.5f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MegaphoneLoud28!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud28: ImageVector? = null
