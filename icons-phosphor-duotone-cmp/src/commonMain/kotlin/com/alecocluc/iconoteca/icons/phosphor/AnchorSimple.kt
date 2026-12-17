package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AnchorSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 112f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(15.64f)
                arcTo(88.15f, 88.15f, 0f, false, true, 136f, 207.63f)
                verticalLineTo(95f)
                arcToRelative(32f, 32f, 0f, true, false, -16f, 0f)
                verticalLineTo(207.63f)
                arcTo(88.15f, 88.15f, 0f, false, true, 40.36f, 128f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(104f, 104f, 0f, false, false, 208f, 0f)
                arcTo(8f, 8f, 0f, false, false, 224f, 112f)
                close()
                moveTo(112f, 64f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 64f)
                close()
            }
        }.build()
        return _AnchorSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorSimple: ImageVector? = null
