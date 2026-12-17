package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VolumeUp: ImageVector
    get() {
        if (_VolumeUp != null) {
            return _VolumeUp!!
        }
        _VolumeUp = ImageVector.Builder(
            name = "VolumeUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 479f)
                quadTo(780f, 385f, 727.5f, 310f)
                quadTo(675f, 235f, 590f, 201f)
                quadTo(578f, 196f, 573f, 185f)
                quadTo(568f, 174f, 573f, 163f)
                quadTo(578f, 151f, 590.5f, 146.5f)
                quadTo(603f, 142f, 616f, 147f)
                quadTo(717f, 188f, 778.5f, 278f)
                quadTo(840f, 368f, 840f, 479f)
                quadTo(840f, 590f, 778.5f, 680f)
                quadTo(717f, 770f, 616f, 811f)
                quadTo(603f, 816f, 590.5f, 811.5f)
                quadTo(578f, 807f, 573f, 795f)
                quadTo(568f, 784f, 573f, 773f)
                quadTo(578f, 762f, 590f, 757f)
                quadTo(675f, 723f, 727.5f, 648f)
                quadTo(780f, 573f, 780f, 479f)
                close()
                moveTo(280f, 600f)
                lineTo(150f, 600f)
                quadTo(137f, 600f, 128.5f, 591.5f)
                quadTo(120f, 583f, 120f, 570f)
                lineTo(120f, 390f)
                quadTo(120f, 377f, 128.5f, 368.5f)
                quadTo(137f, 360f, 150f, 360f)
                lineTo(280f, 360f)
                lineTo(429f, 211f)
                quadTo(443f, 197f, 461.5f, 204.5f)
                quadTo(480f, 212f, 480f, 232f)
                lineTo(480f, 728f)
                quadTo(480f, 748f, 461.5f, 755.5f)
                quadTo(443f, 763f, 429f, 749f)
                lineTo(280f, 600f)
                close()
                moveTo(660f, 480f)
                quadTo(660f, 532f, 634f, 574f)
                quadTo(608f, 616f, 561f, 638f)
                quadTo(553f, 642f, 546.5f, 637f)
                quadTo(540f, 632f, 540f, 624f)
                lineTo(540f, 335f)
                quadTo(540f, 327f, 546.5f, 322f)
                quadTo(553f, 317f, 561f, 321f)
                quadTo(608f, 343f, 634f, 386f)
                quadTo(660f, 429f, 660f, 480f)
                close()
                moveTo(420f, 312f)
                lineTo(307f, 420f)
                lineTo(180f, 420f)
                lineTo(180f, 540f)
                lineTo(307f, 540f)
                lineTo(420f, 649f)
                lineTo(420f, 312f)
                close()
                moveTo(298f, 480f)
                close()
            }
        }.build()
        return _VolumeUp!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeUp: ImageVector? = null
