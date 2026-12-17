package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.RssSimple: ImageVector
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
                moveTo(214f, 200f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                curveToRelative(0f, -80.5f, -65.5f, -146f, -146f, -146f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                curveTo(143.12f, 42f, 214f, 112.88f, 214f, 200f)
                close()
                moveTo(56f, 114f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, 74f, 74f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(86.1f, 86.1f, 0f, false, false, 56f, 114f)
                close()
                moveToRelative(4f, 72f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 60f, 186f)
                close()
            }
        }.build()
        return _RssSimple!!
    }

@Suppress("ObjectPropertyName")
private var _RssSimple: ImageVector? = null
