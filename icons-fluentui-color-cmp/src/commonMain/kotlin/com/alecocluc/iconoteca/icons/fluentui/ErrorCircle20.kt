package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ErrorCircle20: ImageVector
    get() {
        if (_ErrorCircle20 != null) {
            return _ErrorCircle20!!
        }
        _ErrorCircle20 = ImageVector.Builder(
            name = "ErrorCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(4.5f, -0.5f), end = Offset(15f, 19.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(8f, 6f), end = Offset(12f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6.5f)
                close()
                moveTo(10f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _ErrorCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircle20: ImageVector? = null
