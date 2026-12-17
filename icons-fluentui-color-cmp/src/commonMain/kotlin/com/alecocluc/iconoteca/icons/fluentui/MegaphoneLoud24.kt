package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MegaphoneLoud24: ImageVector
    get() {
        if (_MegaphoneLoud24 != null) {
            return _MegaphoneLoud24!!
        }
        _MegaphoneLoud24 = ImageVector.Builder(
            name = "MegaphoneLoud24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF0C74A1), start = Offset(17.71f, 27.14f), end = Offset(14.27f, 18.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 18f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.08f to Color(0xFFE362F8), 0.66f to Color(0x009966FF), start = Offset(10.29f, 15.14f), end = Offset(13.72f, 23.71f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(8f, 18f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(3.63f, 6.28f), end = Offset(15.7f, 18.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.08f, 4.32f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 3.8f, -0.58f)
                lineToRelative(7f, 7.5f)
                curveToRelative(1.09f, 1.18f, 0.7f, 3.07f, -0.76f, 3.72f)
                lineTo(6.97f, 20.34f)
                arcTo(1.8f, 1.8f, 0f, false, true, 5f, 20.01f)
                lineToRelative(-1.43f, -1.36f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -0.4f, -2.1f)
                lineToRelative(5.9f, -12.23f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x009966FF), 0.63f to Color(0xFFE362F8), start = Offset(11.75f, 12.84f), end = Offset(19.41f, 25.42f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(9.08f, 4.32f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 3.8f, -0.58f)
                lineToRelative(7f, 7.5f)
                curveToRelative(1.09f, 1.18f, 0.7f, 3.07f, -0.76f, 3.72f)
                lineTo(6.97f, 20.34f)
                arcTo(1.8f, 1.8f, 0f, false, true, 5f, 20.01f)
                lineToRelative(-1.43f, -1.36f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -0.4f, -2.1f)
                lineToRelative(5.9f, -12.23f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(7.21f, 17.05f), radius = 23.2273f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.21f, 2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, -0.48f)
                lineToRelative(-0.75f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.42f, 0.48f)
                lineToRelative(0.75f, -2.25f)
                close()
                moveToRelative(4.57f, -0.02f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(19f, 8.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MegaphoneLoud24!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud24: ImageVector? = null
