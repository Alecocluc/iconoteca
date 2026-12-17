package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Video32: ImageVector
    get() {
        if (_Video32 != null) {
            return _Video32!!
        }
        _Video32 = ImageVector.Builder(
            name = "Video32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.08f to Color(0xFFF08AF4), 0.39f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(22.7f, 5.23f), radius = 23.3026f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14.75f, 16f)
                lineToRelative(11.72f, -8.07f)
                arcTo(2.25f, 2.25f, 0f, false, true, 30f, 9.78f)
                verticalLineToRelative(12.44f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.53f, 1.85f)
                lineTo(14.75f, 16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), start = Offset(18.4f, 16f), end = Offset(29.99f, 15.58f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveToRelative(14.75f, 16f)
                lineToRelative(11.72f, -8.07f)
                arcTo(2.25f, 2.25f, 0f, false, true, 30f, 9.78f)
                verticalLineToRelative(12.44f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.53f, 1.85f)
                lineTo(14.75f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-1.45f, 6.83f), radius = 30.4287f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-10f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 21.5f)
                verticalLineToRelative(-11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3B148A), 1f to Color(0xFF4B20A0), start = Offset(3.66f, 17f), end = Offset(6.14f, 26.29f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(4f, 20.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 17f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                horizontalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 20.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(7.5f, 19f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _Video32!!
    }

@Suppress("ObjectPropertyName")
private var _Video32: ImageVector? = null
