package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Hide: ImageVector
    get() {
        if (_Hide != null) {
            return _Hide!!
        }
        _Hide = ImageVector.Builder(
            name = "Hide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(376f, 626f)
                lineTo(183f, 819f)
                quadTo(174f, 828f, 162f, 828f)
                quadTo(150f, 828f, 141f, 819.16f)
                quadTo(132f, 810.32f, 132f, 798.16f)
                quadTo(132f, 786f, 141f, 777f)
                lineTo(334f, 584f)
                lineTo(246f, 584f)
                quadTo(233.25f, 584f, 224.63f, 575.32f)
                quadTo(216f, 566.65f, 216f, 553.82f)
                quadTo(216f, 541f, 224.63f, 532.5f)
                quadTo(233.25f, 524f, 246f, 524f)
                lineTo(406f, 524f)
                quadTo(418.75f, 524f, 427.38f, 532.62f)
                quadTo(436f, 541.25f, 436f, 554f)
                lineTo(436f, 714f)
                quadTo(436f, 726.75f, 427.32f, 735.37f)
                quadTo(418.65f, 744f, 405.82f, 744f)
                quadTo(393f, 744f, 384.5f, 735.37f)
                quadTo(376f, 726.75f, 376f, 714f)
                lineTo(376f, 626f)
                close()
                moveTo(627f, 375f)
                lineTo(715f, 375f)
                quadTo(727.75f, 375f, 736.38f, 383.68f)
                quadTo(745f, 392.35f, 745f, 405.18f)
                quadTo(745f, 418f, 736.38f, 426.5f)
                quadTo(727.75f, 435f, 715f, 435f)
                lineTo(555f, 435f)
                quadTo(542.25f, 435f, 533.63f, 426.37f)
                quadTo(525f, 417.75f, 525f, 405f)
                lineTo(525f, 245f)
                quadTo(525f, 232.25f, 533.68f, 223.62f)
                quadTo(542.35f, 215f, 555.18f, 215f)
                quadTo(568f, 215f, 576.5f, 223.62f)
                quadTo(585f, 232.25f, 585f, 245f)
                lineTo(585f, 333f)
                lineTo(777f, 141f)
                quadTo(786f, 132f, 798f, 132f)
                quadTo(810f, 132f, 819f, 140.84f)
                quadTo(828f, 149.68f, 828f, 161.84f)
                quadTo(828f, 174f, 819f, 183f)
                lineTo(627f, 375f)
                close()
            }
        }.build()
        return _Hide!!
    }

@Suppress("ObjectPropertyName")
private var _Hide: ImageVector? = null
