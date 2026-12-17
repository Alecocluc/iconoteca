package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headset16: ImageVector
    get() {
        if (_Headset16 != null) {
            return _Headset16!!
        }
        _Headset16 = ImageVector.Builder(
            name = "Headset16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF9CA5AD), 1f to Color(0xFF70777D), start = Offset(6.38f, 13f), end = Offset(5.67f, 10.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 11f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF383B3D), 1f to Color(0xFF70777D), start = Offset(9.13f, 14.63f), end = Offset(6.58f, 13.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(1.09f, 2.56f), end = Offset(3.82f, 8.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4.5f, 6f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 2.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(12.17f, 7f), end = Offset(12.17f, 11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(12.17f, 7f), end = Offset(12.17f, 11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 7f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(11.19f, 7f), end = Offset(11.19f, 11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.25f, 11f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.25f, 7f)
                horizontalLineTo(4.5f)
                lineToRelative(-1f, 2f)
                lineToRelative(1f, 2f)
                horizontalLineToRelative(1.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(11.19f, 7f), end = Offset(11.19f, 11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.75f)
                lineToRelative(1f, -2f)
                lineToRelative(-1f, -2f)
                horizontalLineTo(9.75f)
                close()
            }
        }.build()
        return _Headset16!!
    }

@Suppress("ObjectPropertyName")
private var _Headset16: ImageVector? = null
