package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AnchorSimple: ImageVector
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
                moveTo(224f, 108f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(11.15f)
                arcTo(84.21f, 84.21f, 0f, false, true, 140f, 203.14f)
                verticalLineTo(97.94f)
                arcToRelative(36f, 36f, 0f, true, false, -24f, 0f)
                verticalLineToRelative(105.2f)
                arcTo(84.21f, 84.21f, 0f, false, true, 44.85f, 132f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(108f, 108f, 0f, false, false, 216f, 0f)
                arcTo(12f, 12f, 0f, false, false, 224f, 108f)
                close()
                moveTo(128f, 52f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 52f)
                close()
            }
        }.build()
        return _AnchorSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorSimple: ImageVector? = null
