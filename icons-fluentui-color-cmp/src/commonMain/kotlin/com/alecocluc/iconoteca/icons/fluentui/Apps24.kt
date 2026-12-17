package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Apps24: ImageVector
    get() {
        if (_Apps24 != null) {
            return _Apps24!!
        }
        _Apps24 = ImageVector.Builder(
            name = "Apps24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF889096), start = Offset(3f, 3f), end = Offset(11.99f, 12.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(21f, 20.32f), end = Offset(12.19f, 11.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.75f, 11.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF55595E), 1f to Color(0xFF383B3D), start = Offset(3f, 11.5f), end = Offset(12.5f, 17.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineTo(12.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2764E7), 1f to Color(0xFF36DFF1), start = Offset(20.56f, 10f), end = Offset(14.38f, 2.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.41f, 2.16f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-3.25f, 3.25f)
                curveToRelative(-0.88f, 0.88f, -2.3f, 0.88f, -3.18f, 0f)
                lineTo(12.16f, 8.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineToRelative(3.25f, -3.25f)
                close()
            }
        }.build()
        return _Apps24!!
    }

@Suppress("ObjectPropertyName")
private var _Apps24: ImageVector? = null
