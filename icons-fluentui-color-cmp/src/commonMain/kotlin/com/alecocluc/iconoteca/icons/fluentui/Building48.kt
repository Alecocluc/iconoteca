package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Building48: ImageVector
    get() {
        if (_Building48 != null) {
            return _Building48!!
        }
        _Building48 = ImageVector.Builder(
            name = "Building48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF2764E7), start = Offset(8f, 5.25f), end = Offset(46.16f, 44.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.25f, 44f)
                curveTo(8.56f, 44f, 8f, 43.44f, 8f, 42.75f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(15.5f)
                curveTo(30.1f, 4f, 32f, 5.9f, 32f, 8.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(3.75f)
                curveTo(38.1f, 19f, 40f, 20.9f, 40f, 23.25f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(9.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(24.38f, 33.57f), end = Offset(31.77f, 41.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(34f, 37.25f)
                verticalLineTo(44f)
                horizontalLineTo(24f)
                lineToRelative(-1f, -4f)
                lineToRelative(1f, -5f)
                horizontalLineToRelative(7.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(14.36f, 36.88f), end = Offset(21.26f, 44.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 37.25f)
                verticalLineTo(44f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(-7.75f)
                curveTo(15.01f, 35f, 14f, 36f, 14f, 37.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(20f, 10f), end = Offset(26f, 34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-2f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(6f, -12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-2f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(10f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _Building48!!
    }

@Suppress("ObjectPropertyName")
private var _Building48: ImageVector? = null
