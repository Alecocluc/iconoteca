package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Person20: ImageVector
    get() {
        if (_Person20 != null) {
            return _Person20!!
        }
        _Person20 = ImageVector.Builder(
            name = "Person20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.33f, 11.93f), end = Offset(8.59f, 19.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 17f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(10f, 10.17f), end = Offset(13.17f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                curveToRelative(1.85f, 0f, 3.58f, -0.39f, 4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, false, 17f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7.9f, 3.06f), end = Offset(11.98f, 9.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Person20!!
    }

@Suppress("ObjectPropertyName")
private var _Person20: ImageVector? = null
