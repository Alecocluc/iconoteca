package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AnchorSimple: ImageVector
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
                moveTo(224f, 114f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(17.8f)
                arcTo(90.13f, 90.13f, 0f, false, true, 134f, 209.78f)
                verticalLineTo(93.4f)
                arcToRelative(30f, 30f, 0f, true, false, -12f, 0f)
                verticalLineTo(209.78f)
                arcTo(90.13f, 90.13f, 0f, false, true, 38.2f, 126f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(102f, 102f, 0f, false, false, 204f, 0f)
                arcTo(6f, 6f, 0f, false, false, 224f, 114f)
                close()
                moveTo(110f, 64f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 110f, 64f)
                close()
            }
        }.build()
        return _AnchorSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorSimple: ImageVector? = null
