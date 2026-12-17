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

public val FluentIcons.Color.Gift24: ImageVector
    get() {
        if (_Gift24 != null) {
            return _Gift24!!
        }
        _Gift24 = ImageVector.Builder(
            name = "Gift24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFBB45EA), 0.35f to Color(0xFF8B57ED), 1f to Color(0xFF5B2AB5), start = Offset(10.98f, 25.73f), end = Offset(10.98f, 8.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 12.5f)
                verticalLineToRelative(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(4f, 18.75f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.2f to Color(0xFF5B2AB5), 0.76f to Color(0xFF8B57ED), 1f to Color(0xFFBB45EA), center = Offset(12f, 4.76f), radius = 23.183f, tileMode = TileMode.Clamp),
            ) {
                moveTo(19.75f, 7f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.6f, -0.43f, 1.1f, -1f, 1.22f)
                horizontalLineTo(4f)
                curveToRelative(-0.57f, -0.11f, -1f, -0.62f, -1f, -1.22f)
                verticalLineToRelative(-3.5f)
                curveTo(3f, 7.56f, 3.56f, 7f, 4.25f, 7f)
                horizontalLineToRelative(15.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB5937), 1f to Color(0xFFFFCD0F), start = Offset(11.25f, 6.38f), end = Offset(11.25f, 20.26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.25f, 22f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB5937), 1f to Color(0xFFFFCD0F), start = Offset(11.25f, -13.43f), end = Offset(11.25f, 21.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.25f, 13f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 8.5f)
                arcTo(3.25f, 3.25f, 0f, true, true, 12f, 3.17f)
                arcToRelative(3.24f, 3.24f, 0f, true, true, 2.5f, 5.33f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(7.75f, 5.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
                moveToRelative(5f, 1.75f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -1.75f, -1.75f)
                verticalLineTo(7f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(15.19f, 8.5f), end = Offset(11.91f, -4.9f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 8.5f)
                arcTo(3.25f, 3.25f, 0f, true, true, 12f, 3.17f)
                arcToRelative(3.24f, 3.24f, 0f, true, true, 2.5f, 5.33f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(7.75f, 5.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
                moveToRelative(5f, 1.75f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -1.75f, -1.75f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Gift24!!
    }

@Suppress("ObjectPropertyName")
private var _Gift24: ImageVector? = null
