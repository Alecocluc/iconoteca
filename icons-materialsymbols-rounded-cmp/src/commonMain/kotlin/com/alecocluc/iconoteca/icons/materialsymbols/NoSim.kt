package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoSim: ImageVector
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
                moveTo(424f, 80f)
                lineTo(740f, 80f)
                quadTo(764.75f, 80f, 782.38f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 663f)
                quadTo(800f, 675.75f, 791.32f, 684.37f)
                quadTo(782.65f, 693f, 769.82f, 693f)
                quadTo(757f, 693f, 748.5f, 684.37f)
                quadTo(740f, 675.75f, 740f, 663f)
                lineTo(740f, 140f)
                lineTo(427f, 140f)
                lineTo(344f, 223f)
                quadTo(335f, 232f, 322f, 232f)
                quadTo(309f, 232f, 300f, 223.39f)
                quadTo(291f, 214f, 291f, 201f)
                quadTo(291f, 188f, 300f, 179f)
                lineTo(381f, 98f)
                quadTo(389f, 90f, 400.28f, 85f)
                quadTo(411.56f, 80f, 424f, 80f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 350f)
                quadTo(160f, 337.56f, 164.5f, 326.28f)
                quadTo(169f, 315f, 178f, 307f)
                lineTo(197f, 289f)
                lineTo(60f, 152f)
                quadTo(51f, 143f, 51f, 131f)
                quadTo(51f, 119f, 60f, 109.61f)
                quadTo(69f, 101f, 81f, 101f)
                quadTo(93f, 101f, 102f, 110f)
                lineTo(867f, 875f)
                quadTo(876f, 884f, 876f, 896.16f)
                quadTo(876f, 908.32f, 867.39f, 917.16f)
                quadTo(858f, 926f, 845.9f, 926f)
                quadTo(833.8f, 926f, 825f, 917f)
                lineTo(242f, 333f)
                lineTo(220f, 355f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 748f)
                lineTo(800f, 808f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(535f, 458f)
                close()
                moveTo(489f, 580f)
                close()
            }
        }.build()
        return _NoSim!!
    }

@Suppress("ObjectPropertyName")
private var _NoSim: ImageVector? = null
