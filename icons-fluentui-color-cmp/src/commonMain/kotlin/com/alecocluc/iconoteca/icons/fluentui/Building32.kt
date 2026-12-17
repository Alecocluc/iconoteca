package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Building32: ImageVector
    get() {
        if (_Building32 != null) {
            return _Building32!!
        }
        _Building32 = ImageVector.Builder(
            name = "Building32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF2764E7), start = Offset(4f, 2.88f), end = Offset(30.61f, 32.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 30f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(16.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(22f)
                verticalLineTo(5.25f)
                curveTo(22f, 3.45f, 20.54f, 2f, 18.75f, 2f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(22f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(16f, 23f), end = Offset(21.15f, 29.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.5f, 24f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(30f)
                horizontalLineToRelative(-7f)
                lineToRelative(-1f, -2.5f)
                lineToRelative(1f, -3.5f)
                horizontalLineToRelative(5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(9.25f, 25.31f), end = Offset(14.08f, 30.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 24f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(30f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(12.9f, 5.56f), end = Offset(17.65f, 22.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(1.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(3.5f, -8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(1.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(15.5f, 20f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(6.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _Building32!!
    }

@Suppress("ObjectPropertyName")
private var _Building32: ImageVector? = null
