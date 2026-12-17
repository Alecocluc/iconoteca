package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 840f)
                quadTo(83f, 840f, 76.5f, 836f)
                quadTo(70f, 832f, 66f, 825f)
                quadTo(62f, 818f, 61.5f, 810.5f)
                quadTo(61f, 803f, 66f, 795f)
                lineTo(454f, 125f)
                quadTo(459f, 117f, 465.5f, 113.5f)
                quadTo(472f, 110f, 480f, 110f)
                quadTo(488f, 110f, 494.5f, 113.5f)
                quadTo(501f, 117f, 506f, 125f)
                lineTo(894f, 795f)
                quadTo(899f, 803f, 898.5f, 810.5f)
                quadTo(898f, 818f, 894f, 825f)
                quadTo(890f, 832f, 883.5f, 836f)
                quadTo(877f, 840f, 868f, 840f)
                lineTo(92f, 840f)
                close()
                moveTo(144f, 780f)
                lineTo(816f, 780f)
                lineTo(480f, 200f)
                lineTo(144f, 780f)
                close()
                moveTo(505.5f, 714.5f)
                quadTo(514f, 706f, 514f, 693f)
                quadTo(514f, 680f, 505.5f, 671.5f)
                quadTo(497f, 663f, 484f, 663f)
                quadTo(471f, 663f, 462.5f, 671.5f)
                quadTo(454f, 680f, 454f, 693f)
                quadTo(454f, 706f, 462.5f, 714.5f)
                quadTo(471f, 723f, 484f, 723f)
                quadTo(497f, 723f, 505.5f, 714.5f)
                close()
                moveTo(505.5f, 603.5f)
                quadTo(514f, 595f, 514f, 582f)
                lineTo(514f, 418f)
                quadTo(514f, 405f, 505.5f, 396.5f)
                quadTo(497f, 388f, 484f, 388f)
                quadTo(471f, 388f, 462.5f, 396.5f)
                quadTo(454f, 405f, 454f, 418f)
                lineTo(454f, 582f)
                quadTo(454f, 595f, 462.5f, 603.5f)
                quadTo(471f, 612f, 484f, 612f)
                quadTo(497f, 612f, 505.5f, 603.5f)
                close()
                moveTo(480f, 490f)
                close()
            }
        }.build()
        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null
