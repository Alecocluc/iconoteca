package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AudioVideoReceiver: ImageVector
    get() {
        if (_AudioVideoReceiver != null) {
            return _AudioVideoReceiver!!
        }
        _AudioVideoReceiver = ImageVector.Builder(
            name = "AudioVideoReceiver",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 620f)
                close()
                moveTo(80f, 680f)
                lineTo(80f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 680f)
                lineTo(800f, 680f)
                lineTo(800f, 760f)
                lineTo(740f, 760f)
                lineTo(740f, 680f)
                lineTo(220f, 680f)
                lineTo(220f, 760f)
                lineTo(160f, 760f)
                lineTo(160f, 680f)
                lineTo(80f, 680f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 260f)
                lineTo(140f, 620f)
                close()
                moveTo(736.5f, 496.5f)
                quadTo(760f, 473f, 760f, 440f)
                quadTo(760f, 407f, 736.5f, 383.5f)
                quadTo(713f, 360f, 680f, 360f)
                quadTo(647f, 360f, 623.5f, 383.5f)
                quadTo(600f, 407f, 600f, 440f)
                quadTo(600f, 473f, 623.5f, 496.5f)
                quadTo(647f, 520f, 680f, 520f)
                quadTo(713f, 520f, 736.5f, 496.5f)
                close()
                moveTo(240f, 520f)
                lineTo(540f, 520f)
                lineTo(540f, 360f)
                lineTo(240f, 360f)
                lineTo(240f, 520f)
                close()
            }
        }.build()
        return _AudioVideoReceiver!!
    }

@Suppress("ObjectPropertyName")
private var _AudioVideoReceiver: ImageVector? = null
