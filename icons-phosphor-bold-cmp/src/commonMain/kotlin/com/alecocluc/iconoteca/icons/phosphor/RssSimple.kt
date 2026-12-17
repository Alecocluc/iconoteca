package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.RssSimple: ImageVector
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
                moveTo(220f, 200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                curveToRelative(0f, -77.2f, -62.8f, -140f, -140f, -140f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                curveTo(146.43f, 36f, 220f, 109.57f, 220f, 200f)
                close()
                moveTo(56f, 108f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, 68f, 68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(92.1f, 92.1f, 0f, false, false, 56f, 108f)
                close()
                moveToRelative(4f, 72f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 60f, 180f)
                close()
            }
        }.build()
        return _RssSimple!!
    }

@Suppress("ObjectPropertyName")
private var _RssSimple: ImageVector? = null
