package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.GiftCard20: ImageVector
    get() {
        if (_GiftCard20 != null) {
            return _GiftCard20!!
        }
        _GiftCard20 = ImageVector.Builder(
            name = "GiftCard20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBB45EA), 0.47f to Color(0xFF8B57ED), 1f to Color(0xFF5B2AB5), start = Offset(2f, 0.25f), end = Offset(11.93f, 20.29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 16f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFB5937), 0.38f to Color(0xFFFFCD0F), center = Offset(8f, 10f), radius = 20.5f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 9f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(18f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(16f)
                horizontalLineTo(7f)
                verticalLineToRelative(-5.5f)
                horizontalLineTo(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 0.8f to Color(0xFFFFCD0F), start = Offset(8f, -14.5f), end = Offset(7.5f, 20.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.54f, 10.48f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, 1.3f, -3.82f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.09f, -0.09f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -1.8f, 3.91f)
                lineToRelative(-1.23f, 1.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.97f, -1.97f)
                lineToRelative(1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.24f, -1.24f)
                close()
                moveToRelative(0.24f, -2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.28f, 0.53f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.53f, -1.28f)
                close()
                moveTo(7f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.75f, 0.75f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.75f)
                close()
            }
        }.build()
        return _GiftCard20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard20: ImageVector? = null
