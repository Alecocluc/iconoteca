package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AnchorSimple: ImageVector
    get() {
        if (_AnchorSimple != null) {
            return _AnchorSimple!!
        }
        _AnchorSimple = ImageVector.Builder(
            name = "AnchorSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 120f)
                arcToRelative(104f, 104f, 0f, false, true, -208f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(40.36f)
                arcTo(88.15f, 88.15f, 0f, false, false, 120f, 207.63f)
                verticalLineTo(90.83f)
                arcToRelative(28f, 28f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(116.8f)
                arcTo(88.15f, 88.15f, 0f, false, false, 215.64f, 128f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 232f, 120f)
                close()
            }
        }.build()
        return _AnchorSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorSimple: ImageVector? = null
