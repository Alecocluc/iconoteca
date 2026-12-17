package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonHeart20: ImageVector
    get() {
        if (_PersonHeart20 != null) {
            return _PersonHeart20!!
        }
        _PersonHeart20 = ImageVector.Builder(
            name = "PersonHeart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.33f, 11.93f), end = Offset(7.59f, 19.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 13.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 16f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -0.45f, -1.26f)
                arcToRelative(2f, 2f, 0f, false, false, -1.05f, 1.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(9f, 10.17f), end = Offset(12.17f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 13.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 16f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -0.45f, -1.26f)
                arcToRelative(2f, 2f, 0f, false, false, -1.05f, 1.76f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.44f to Color(0xFF30116E), 0.56f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(15f, 15.5f), radius = 7.0711f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(14.5f, 13.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 16f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -0.45f, -1.26f)
                arcToRelative(2f, 2f, 0f, false, false, -1.05f, 1.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.9f, 3.06f), end = Offset(10.98f, 9.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFC92CB), 1f to Color(0xFFD7257D), start = Offset(11f, 11.5f), end = Offset(16.2f, 20.09f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14.5f, 12f)
                lineToRelative(-0.63f, -0.49f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.24f, 3.5f)
                lineToRelative(3.5f, 3.83f)
                curveToRelative(0.2f, 0.22f, 0.54f, 0.22f, 0.74f, 0f)
                lineToRelative(3.5f, -3.83f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.24f, -3.5f)
                lineToRelative(-0.63f, 0.5f)
                close()
            }
        }.build()
        return _PersonHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart20: ImageVector? = null
