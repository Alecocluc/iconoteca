package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headphones48: ImageVector
    get() {
        if (_Headphones48 != null) {
            return _Headphones48!!
        }
        _Headphones48 = ImageVector.Builder(
            name = "Headphones48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(-8.5f, 7.76f), end = Offset(3.95f, 34.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                verticalLineToRelative(4f)
                lineToRelative(1.5f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, true, false, -40f, 0f)
                verticalLineToRelative(4f)
                lineToRelative(1f, 1f)
                lineToRelative(1.5f, -1f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-10.29f, 4f), end = Offset(-5.6f, 24.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                verticalLineToRelative(4f)
                lineToRelative(1.5f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, true, false, -40f, 0f)
                verticalLineToRelative(4f)
                lineToRelative(1f, 1f)
                lineToRelative(1.5f, -1f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(24f, 28f), end = Offset(24f, 42.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 38.25f)
                verticalLineTo(28f)
                horizontalLineToRelative(2.5f)
                lineToRelative(3.5f, 7f)
                lineToRelative(-3.5f, 8f)
                arcTo(5.74f, 5.74f, 0f, false, true, 4f, 38.24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(24f, 28f), end = Offset(24f, 42.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(44f, 38.25f)
                curveToRelative(0f, 1.97f, -0.99f, 3.7f, -2.5f, 4.74f)
                lineToRelative(-3f, -7.49f)
                lineToRelative(3f, -7.5f)
                horizontalLineTo(44f)
                verticalLineToRelative(10.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(21.81f, 28f), end = Offset(21.81f, 44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 28f)
                verticalLineToRelative(15f)
                curveToRelative(0.92f, 0.63f, 2.04f, 1f, 3.25f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-13.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(21.81f, 28f), end = Offset(21.81f, 44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(41.5f, 43f)
                verticalLineTo(28f)
                horizontalLineToRelative(-9.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6f)
                curveToRelative(1.2f, 0f, 2.33f, -0.37f, 3.25f, -1f)
                close()
            }
        }.build()
        return _Headphones48!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones48: ImageVector? = null
