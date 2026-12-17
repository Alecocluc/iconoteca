package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ErrorCircle24: ImageVector
    get() {
        if (_ErrorCircle24 != null) {
            return _ErrorCircle24!!
        }
        _ErrorCircle24 = ImageVector.Builder(
            name = "ErrorCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(5.13f, -1.13f), end = Offset(18.25f, 23.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(9.33f, 7f), end = Offset(14.13f, 17.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineToRelative(5.24f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineTo(7.88f)
                arcTo(1f, 1f, 0f, false, false, 12f, 7f)
                close()
            }
        }.build()
        return _ErrorCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircle24: ImageVector? = null
