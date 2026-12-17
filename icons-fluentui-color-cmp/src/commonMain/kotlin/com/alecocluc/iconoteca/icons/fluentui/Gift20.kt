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

public val FluentIcons.Color.Gift20: ImageVector
    get() {
        if (_Gift20 != null) {
            return _Gift20!!
        }
        _Gift20 = ImageVector.Builder(
            name = "Gift20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFBB45EA), 0.35f to Color(0xFF8B57ED), 1f to Color(0xFF5B2AB5), start = Offset(9.23f, 21.54f), end = Offset(9.23f, 5.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 9f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 15.5f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.2f to Color(0xFF5B2AB5), 0.76f to Color(0xFF8B57ED), 1f to Color(0xFFBB45EA), center = Offset(10f, 4.5f), radius = 18.0312f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 6f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 18f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB5937), 1f to Color(0xFFFFCD0F), start = Offset(9.25f, 5.5f), end = Offset(9.25f, 16.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.25f, 18f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 5.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(5.75f)
                horizontalLineToRelative(1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB5937), 1f to Color(0xFFFFCD0F), start = Offset(9.25f, -12.46f), end = Offset(9.25f, 17.29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.75f, 5.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(5.75f)
                horizontalLineToRelative(1.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(12.64f, 7.25f), end = Offset(9.79f, -4.06f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10f, 2.61f)
                lineToRelative(0.06f, -0.05f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 1.92f, 4.69f)
                arcToRelative(175.3f, 175.3f, 0f, false, false, -1.23f, 0f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3632.8f, 3632.8f, 0f, false, false, -1.23f, 0f)
                arcTo(2.74f, 2.74f, 0f, true, true, 10f, 2.61f)
                close()
                moveToRelative(2.88f, 1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.13f, 0.89f)
                verticalLineToRelative(1.25f)
                horizontalLineToRelative(1.24f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0.9f, -2.13f)
                close()
                moveToRelative(-3.63f, 0.89f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.24f, 1.25f)
                horizontalLineToRelative(1.24f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _Gift20!!
    }

@Suppress("ObjectPropertyName")
private var _Gift20: ImageVector? = null
