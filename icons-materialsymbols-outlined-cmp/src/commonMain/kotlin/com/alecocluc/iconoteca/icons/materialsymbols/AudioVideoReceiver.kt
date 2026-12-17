package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AudioVideoReceiver: ImageVector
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
                moveTo(190f, 760f)
                quadTo(178f, 760f, 169f, 751f)
                quadTo(160f, 742f, 160f, 730f)
                lineTo(160f, 680f)
                lineTo(140f, 680f)
                quadTo(116f, 680f, 98f, 662f)
                quadTo(80f, 644f, 80f, 620f)
                lineTo(80f, 260f)
                quadTo(80f, 236f, 98f, 218f)
                quadTo(116f, 200f, 140f, 200f)
                lineTo(820f, 200f)
                quadTo(844f, 200f, 862f, 218f)
                quadTo(880f, 236f, 880f, 260f)
                lineTo(880f, 620f)
                quadTo(880f, 644f, 862f, 662f)
                quadTo(844f, 680f, 820f, 680f)
                lineTo(800f, 680f)
                lineTo(800f, 730f)
                quadTo(800f, 742f, 791.38f, 751f)
                quadTo(782.75f, 760f, 770f, 760f)
                quadTo(758f, 760f, 749f, 751f)
                quadTo(740f, 742f, 740f, 730f)
                lineTo(740f, 680f)
                lineTo(220f, 680f)
                lineTo(220f, 730f)
                quadTo(220f, 742f, 211.38f, 751f)
                quadTo(202.75f, 760f, 190f, 760f)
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
