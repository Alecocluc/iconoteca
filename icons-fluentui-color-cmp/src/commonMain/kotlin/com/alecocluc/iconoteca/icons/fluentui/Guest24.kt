package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Guest24: ImageVector
    get() {
        if (_Guest24 != null) {
            return _Guest24!!
        }
        _Guest24 = ImageVector.Builder(
            name = "Guest24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 0.22f to Color(0xFF35DAF1), 1f to Color(0xFF2764E7), start = Offset(-1.33f, -2.37f), end = Offset(18.82f, 16.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 17.74f, 2f)
                horizontalLineTo(6.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 4.26f)
                verticalLineToRelative(15.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.26f, 22f)
                horizontalLineToRelative(11.5f)
                lineToRelative(0.15f, -0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, -2.25f)
                verticalLineTo(4.1f)
                close()
                moveToRelative(-9.25f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.55f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(14.48f, 4.46f), end = Offset(20.45f, 24.83f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(20f, 4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 17.74f, 2f)
                horizontalLineTo(6.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 4.26f)
                verticalLineToRelative(15.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.26f, 22f)
                horizontalLineToRelative(11.5f)
                lineToRelative(0.15f, -0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, -2.25f)
                verticalLineTo(4.1f)
                close()
                moveToRelative(-9.25f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(18f, 23.36f), end = Offset(13.24f, 7.83f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(14.75f, 15f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.84f, -1.47f, 2.75f, -4f, 2.75f)
                curveToRelative(-2.53f, 0f, -4f, -0.91f, -4f, -2.76f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.68f, 0.56f, -1.24f, 1.25f, -1.24f)
                horizontalLineToRelative(5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(15.75f, 18.28f), end = Offset(7.82f, 3.74f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(12f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _Guest24!!
    }

@Suppress("ObjectPropertyName")
private var _Guest24: ImageVector? = null
