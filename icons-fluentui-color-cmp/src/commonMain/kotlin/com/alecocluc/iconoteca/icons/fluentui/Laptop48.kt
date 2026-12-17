package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Laptop48: ImageVector
    get() {
        if (_Laptop48 != null) {
            return _Laptop48!!
        }
        _Laptop48 = ImageVector.Builder(
            name = "Laptop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(44f, 38f), end = Offset(41.79f, 25.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(35.8f, 32f)
                horizontalLineToRelative(-0.3f)
                lineToRelative(-11f, -0.5f)
                lineToRelative(-12f, 0.5f)
                horizontalLineToRelative(-0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.4f, 0.08f)
                lineTo(5.16f, 35f)
                curveToRelative(-0.7f, 0.3f, -1.15f, 1f, -1.15f, 1.75f)
                horizontalLineToRelative(40f)
                curveToRelative(0f, -0.76f, -0.45f, -1.45f, -1.15f, -1.75f)
                lineToRelative(-6.66f, -2.92f)
                arcToRelative(1f, 1f, 0f, false, false, -0.4f, -0.08f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(44f, 37.82f), end = Offset(43.71f, 33.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 35.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(5.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(30.4f, 8f), end = Offset(31.9f, 35.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 12.25f)
                curveTo(8f, 9.9f, 9.9f, 8f, 12.25f, 8f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 8f, 40f, 9.9f, 40f, 12.25f)
                verticalLineToRelative(15.5f)
                curveTo(40f, 30.1f, 38.1f, 32f, 35.75f, 32f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 27.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _Laptop48!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop48: ImageVector? = null
