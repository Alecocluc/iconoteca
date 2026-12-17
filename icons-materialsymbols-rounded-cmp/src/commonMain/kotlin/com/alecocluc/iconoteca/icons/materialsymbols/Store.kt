package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Store: ImageVector
    get() {
        if (_Store != null) {
            return _Store!!
        }
        _Store = ImageVector.Builder(
            name = "Store",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 160f)
                lineTo(772f, 160f)
                quadTo(784.75f, 160f, 793.38f, 168.68f)
                quadTo(802f, 177.35f, 802f, 190.18f)
                quadTo(802f, 203f, 793.38f, 211.5f)
                quadTo(784.75f, 220f, 772f, 220f)
                lineTo(190f, 220f)
                quadTo(177.25f, 220f, 168.63f, 211.32f)
                quadTo(160f, 202.65f, 160f, 189.82f)
                quadTo(160f, 177f, 168.63f, 168.5f)
                quadTo(177.25f, 160f, 190f, 160f)
                close()
                moveTo(195f, 800f)
                quadTo(182.25f, 800f, 173.63f, 791.37f)
                quadTo(165f, 782.75f, 165f, 770f)
                lineTo(165f, 542f)
                lineTo(140f, 542f)
                quadTo(125.86f, 542f, 116.93f, 531f)
                quadTo(108f, 520f, 111f, 506f)
                lineTo(155f, 304f)
                quadTo(157f, 293f, 165.25f, 286.5f)
                quadTo(173.5f, 280f, 184f, 280f)
                lineTo(777f, 280f)
                quadTo(787.5f, 280f, 795.75f, 286.5f)
                quadTo(804f, 293f, 806f, 304f)
                lineTo(850f, 506f)
                quadTo(853f, 520f, 844.07f, 531f)
                quadTo(835.14f, 542f, 821f, 542f)
                lineTo(796f, 542f)
                lineTo(796f, 770f)
                quadTo(796f, 782.75f, 787.32f, 791.37f)
                quadTo(778.65f, 800f, 765.82f, 800f)
                quadTo(753f, 800f, 744.5f, 791.37f)
                quadTo(736f, 782.75f, 736f, 770f)
                lineTo(736f, 542f)
                lineTo(547f, 542f)
                lineTo(547f, 770f)
                quadTo(547f, 782.75f, 538.38f, 791.37f)
                quadTo(529.75f, 800f, 517f, 800f)
                lineTo(195f, 800f)
                close()
                moveTo(225f, 740f)
                lineTo(487f, 740f)
                lineTo(487f, 542f)
                lineTo(225f, 542f)
                lineTo(225f, 740f)
                close()
                moveTo(175f, 482f)
                lineTo(786f, 482f)
                lineTo(175f, 482f)
                close()
                moveTo(175f, 482f)
                lineTo(786f, 482f)
                lineTo(755f, 340f)
                lineTo(206f, 340f)
                lineTo(175f, 482f)
                close()
            }
        }.build()
        return _Store!!
    }

@Suppress("ObjectPropertyName")
private var _Store: ImageVector? = null
