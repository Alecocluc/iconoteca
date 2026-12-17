package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RssSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 200f)
                horizontalLineTo(56f)
                verticalLineTo(48f)
                arcTo(152f, 152f, 0f, false, true, 208f, 200f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                curveToRelative(0f, -79.4f, -64.6f, -144f, -144f, -144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                curveTo(144.22f, 40f, 216f, 111.78f, 216f, 200f)
                close()
                moveTo(56f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, 72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(88.1f, 88.1f, 0f, false, false, 56f, 112f)
                close()
                moveToRelative(4f, 72f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 60f, 184f)
                close()
            }
        }.build()
        return _RssSimple!!
    }

@Suppress("ObjectPropertyName")
private var _RssSimple: ImageVector? = null
