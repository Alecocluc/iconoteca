package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ScanPerson16: ImageVector
    get() {
        if (_ScanPerson16 != null) {
            return _ScanPerson16!!
        }
        _ScanPerson16 = ImageVector.Builder(
            name = "ScanPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.38f, 11.4f), end = Offset(5.99f, 14.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(14f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(8f, 10.64f), end = Offset(8.85f, 15.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(14f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.56f, 4.73f), end = Offset(9.36f, 9.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.75f, 6.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.02f to Color(0xFF3DCBFF), 1f to Color(0xFF0094F0), start = Offset(0.45f, -0.17f), end = Offset(11.43f, 17.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(3.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 3.5f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(-8f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 12.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ScanPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _ScanPerson16: ImageVector? = null
