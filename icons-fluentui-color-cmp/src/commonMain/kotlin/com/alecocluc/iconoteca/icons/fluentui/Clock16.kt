package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clock16: ImageVector
    get() {
        if (_Clock16 != null) {
            return _Clock16!!
        }
        _Clock16 = ImageVector.Builder(
            name = "Clock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(4f, 1.33f), end = Offset(10f, 14.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFD1D1FF), start = Offset(7.26f, 5.61f), end = Offset(6.23f, 8.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.49f, -0.41f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Clock16!!
    }

@Suppress("ObjectPropertyName")
private var _Clock16: ImageVector? = null
