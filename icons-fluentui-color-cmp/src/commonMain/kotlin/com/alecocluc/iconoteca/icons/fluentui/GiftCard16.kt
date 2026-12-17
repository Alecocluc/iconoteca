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

public val FluentIcons.Color.GiftCard16: ImageVector
    get() {
        if (_GiftCard16 != null) {
            return _GiftCard16!!
        }
        _GiftCard16 = ImageVector.Builder(
            name = "GiftCard16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFCECECE)),
            ) {
                moveTo(1f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBB45EA), 0.47f to Color(0xFF8B57ED), 1f to Color(0xFF5B2AB5), start = Offset(1f, -0.13f), end = Offset(9.03f, 16.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.99f)
                lineToRelative(-0.01f, 5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                horizontalLineTo(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFB5937), 0.38f to Color(0xFFFFCD0F), center = Offset(6.25f, 8f), radius = 17.9375f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 7f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.99f)
                lineToRelative(-0.01f, 5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                horizontalLineTo(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF515151)),
            ) {
                moveTo(4.3f, 7.99f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.2f, -2.6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.2f, 2.6f)
                lineToRelative(1.15f, 1.16f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(5.5f, 8.21f)
                lineTo(3.85f, 9.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(4.3f, 7.99f)
                close()
                moveTo(4.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(2f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.5f, 0.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 0.8f to Color(0xFFFFCD0F), start = Offset(5.67f, -9.64f), end = Offset(5.28f, 15.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.3f, 7.99f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.2f, -2.6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.2f, 2.6f)
                lineToRelative(1.15f, 1.16f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(5.5f, 8.21f)
                lineTo(3.85f, 9.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(4.3f, 7.99f)
                close()
                moveTo(4.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(2f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _GiftCard16!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard16: ImageVector? = null
