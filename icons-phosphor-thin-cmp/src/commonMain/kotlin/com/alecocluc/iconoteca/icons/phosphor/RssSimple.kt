package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RssSimple: ImageVector
    get() {
        if (_RssSimple != null) {
            return _RssSimple!!
        }
        _RssSimple = ImageVector.Builder(
            name = "RssSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                curveToRelative(0f, -81.61f, -66.39f, -148f, -148f, -148f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                curveTo(142f, 44f, 212f, 114f, 212f, 200f)
                close()
                moveTo(56f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, 76f, 76f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcTo(84.09f, 84.09f, 0f, false, false, 56f, 116f)
                close()
                moveToRelative(4f, 72f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 60f, 188f)
                close()
            }
        }.build()
        return _RssSimple!!
    }

@Suppress("ObjectPropertyName")
private var _RssSimple: ImageVector? = null
