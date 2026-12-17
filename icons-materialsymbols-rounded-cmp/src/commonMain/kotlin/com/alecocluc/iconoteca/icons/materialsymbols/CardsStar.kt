package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CardsStar: ImageVector
    get() {
        if (_CardsStar != null) {
            return _CardsStar!!
        }
        _CardsStar = ImageVector.Builder(
            name = "CardsStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(493f, 502f)
                lineTo(569f, 456f)
                lineTo(645f, 502f)
                quadTo(650f, 504f, 654f, 501.33f)
                quadTo(658f, 498.67f, 656f, 494f)
                lineTo(636f, 407f)
                lineTo(703f, 349f)
                quadTo(707f, 346f, 705.5f, 341.5f)
                quadTo(704f, 337f, 699f, 336f)
                lineTo(611f, 329f)
                lineTo(576f, 247f)
                quadTo(574.5f, 242f, 569.25f, 242f)
                quadTo(564f, 242f, 562f, 247f)
                lineTo(527f, 329f)
                lineTo(439f, 336f)
                quadTo(434f, 337f, 432.5f, 341.5f)
                quadTo(431f, 346f, 435f, 349f)
                lineTo(502f, 407f)
                lineTo(482f, 494f)
                quadTo(480f, 498.67f, 484f, 501.33f)
                quadTo(488f, 504f, 493f, 502f)
                close()
                moveTo(318f, 702f)
                quadTo(294f, 702f, 276f, 684f)
                quadTo(258f, 666f, 258f, 642f)
                lineTo(258f, 140f)
                quadTo(258f, 116f, 276f, 98f)
                quadTo(294f, 80f, 318f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 642f)
                quadTo(880f, 666f, 862f, 684f)
                quadTo(844f, 702f, 820f, 702f)
                lineTo(318f, 702f)
                close()
                moveTo(318f, 642f)
                lineTo(820f, 642f)
                lineTo(820f, 140f)
                lineTo(318f, 140f)
                lineTo(318f, 642f)
                close()
                moveTo(569f, 391f)
                close()
                moveTo(206f, 820f)
                close()
                moveTo(213f, 879f)
                quadTo(188f, 882f, 168.5f, 867.5f)
                quadTo(149f, 853f, 146f, 828f)
                lineTo(82f, 330f)
                quadTo(79f, 305f, 94.5f, 285f)
                quadTo(110f, 265f, 135f, 262f)
                lineTo(167f, 259f)
                quadTo(181f, 257f, 190f, 266.14f)
                quadTo(199f, 275.29f, 199f, 289f)
                quadTo(199f, 301f, 191.42f, 308.92f)
                quadTo(183.83f, 316.84f, 173f, 319f)
                lineTo(142f, 322f)
                lineTo(207f, 820f)
                lineTo(776f, 751f)
                quadTo(788f, 749f, 798f, 757f)
                quadTo(808f, 765f, 810f, 777.39f)
                quadTo(812f, 789.78f, 804.5f, 798.89f)
                quadTo(797f, 808f, 784f, 810f)
                lineTo(213f, 879f)
                close()
            }
        }.build()
        return _CardsStar!!
    }

@Suppress("ObjectPropertyName")
private var _CardsStar: ImageVector? = null
