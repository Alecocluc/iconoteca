package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShareNetwork: ImageVector
    get() {
        if (_ShareNetwork != null) {
            return _ShareNetwork!!
        }
        _ShareNetwork = ImageVector.Builder(
            name = "ShareNetwork",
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
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 208f, 200f)
                close()
                moveTo(176f, 88f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 176f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 160f)
                arcToRelative(39.89f, 39.89f, 0f, false, false, -28.62f, 12.09f)
                lineToRelative(-46.1f, -29.63f)
                arcToRelative(39.8f, 39.8f, 0f, false, false, 0f, -28.92f)
                lineToRelative(46.1f, -29.63f)
                arcToRelative(40f, 40f, 0f, true, false, -8.66f, -13.45f)
                lineToRelative(-46.1f, 29.63f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 55.82f)
                lineToRelative(46.1f, 29.63f)
                arcTo(40f, 40f, 0f, true, false, 176f, 160f)
                close()
                moveToRelative(0f, -128f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 32f)
                close()
                moveTo(64f, 152f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 64f, 152f)
                close()
                moveToRelative(112f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 224f)
                close()
            }
        }.build()
        return _ShareNetwork!!
    }

@Suppress("ObjectPropertyName")
private var _ShareNetwork: ImageVector? = null
