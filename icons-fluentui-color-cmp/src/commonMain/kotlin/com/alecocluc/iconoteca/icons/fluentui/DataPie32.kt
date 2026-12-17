package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataPie32: ImageVector
    get() {
        if (_DataPie32 != null) {
            return _DataPie32!!
        }
        _DataPie32 = ImageVector.Builder(
            name = "DataPie32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 0.64f to Color(0xFFEA71EF), start = Offset(25.99f, 29f), end = Offset(-10.79f, -7.78f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, -1.05f, -1f)
                arcTo(11.5f, 11.5f, 0f, true, false, 26f, 18.05f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1.05f)
                horizontalLineTo(17.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineTo(7.01f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(27.99f, 12.8f), end = Offset(19.4f, 3.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.05f, 3.01f)
                arcToRelative(1f, 1f, 0f, false, false, -1.05f, 1f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.99f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1.05f)
                arcTo(11.5f, 11.5f, 0f, false, false, 18.05f, 3.01f)
                close()
            }
        }.build()
        return _DataPie32!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie32: ImageVector? = null
