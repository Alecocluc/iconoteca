package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AnchorSimple: ImageVector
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
                moveTo(224f, 116f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(19.91f)
                arcTo(92.13f, 92.13f, 0f, false, true, 132f, 211.91f)
                verticalLineTo(91.71f)
                arcToRelative(28f, 28f, 0f, true, false, -8f, 0f)
                verticalLineToRelative(120.2f)
                arcTo(92.13f, 92.13f, 0f, false, true, 36.09f, 124f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(100f, 100f, 0f, false, false, 200f, 0f)
                arcTo(4f, 4f, 0f, false, false, 224f, 116f)
                close()
                moveTo(108f, 64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 64f)
                close()
            }
        }.build()
        return _AnchorSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorSimple: ImageVector? = null
