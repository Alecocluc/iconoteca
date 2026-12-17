package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NoSim: ImageVector
    get() {
        if (_NoSim != null) {
            return _NoSim!!
        }
        _NoSim = ImageVector.Builder(
            name = "NoSim",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(299f, 222f)
                quadTo(290f, 213f, 290f, 201f)
                quadTo(290f, 189f, 299f, 180f)
                lineTo(381f, 98f)
                quadTo(389f, 90f, 400.5f, 85f)
                quadTo(412f, 80f, 424f, 80f)
                lineTo(740f, 80f)
                quadTo(765f, 80f, 782.5f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 651f)
                quadTo(800f, 671f, 781.5f, 678.5f)
                quadTo(763f, 686f, 749f, 672f)
                lineTo(299f, 222f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 350f)
                quadTo(160f, 338f, 164.5f, 326.5f)
                quadTo(169f, 315f, 178f, 307f)
                lineTo(197f, 289f)
                lineTo(60f, 152f)
                quadTo(51f, 143f, 51f, 131f)
                quadTo(51f, 119f, 60f, 110f)
                quadTo(69f, 101f, 81f, 101f)
                quadTo(93f, 101f, 102f, 110f)
                lineTo(867f, 875f)
                quadTo(876f, 884f, 876f, 896f)
                quadTo(876f, 908f, 867f, 917f)
                quadTo(858f, 926f, 846f, 926f)
                quadTo(834f, 926f, 825f, 917f)
                lineTo(657f, 749f)
                lineTo(699f, 707f)
                lineTo(800f, 808f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
            }
        }.build()
        return _NoSim!!
    }

@Suppress("ObjectPropertyName")
private var _NoSim: ImageVector? = null
