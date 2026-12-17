package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Alert24: ImageVector
    get() {
        if (_Alert24 != null) {
            return _Alert24!!
        }
        _Alert24 = ImageVector.Builder(
            name = "Alert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(12f, 17.5f), end = Offset(12.02f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 18f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(21.03f, 18f), end = Offset(5.58f, 3.78f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                verticalLineToRelative(4f)
                lineToRelative(1.42f, 3.16f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.87f, 1.34f)
                horizontalLineTo(3.95f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.86f, -1.34f)
                lineTo(4.5f, 13.5f)
                verticalLineTo(9.24f)
                arcTo(7.5f, 7.5f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _Alert24!!
    }

@Suppress("ObjectPropertyName")
private var _Alert24: ImageVector? = null
