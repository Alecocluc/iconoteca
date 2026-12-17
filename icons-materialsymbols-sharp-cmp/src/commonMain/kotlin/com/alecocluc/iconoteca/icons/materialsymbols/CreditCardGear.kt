package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CreditCardGear: ImageVector
    get() {
        if (_CreditCardGear != null) {
            return _CreditCardGear!!
        }
        _CreditCardGear = ImageVector.Builder(
            name = "CreditCardGear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(140f, 420f)
                lineTo(140f, 440f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 329f)
                lineTo(820f, 329f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 329f)
                close()
                moveTo(454f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 473f)
                quadTo(845f, 448f, 803.5f, 434f)
                quadTo(762f, 420f, 716f, 420f)
                quadTo(678f, 420f, 642f, 430f)
                quadTo(606f, 440f, 575f, 458f)
                lineTo(140f, 458f)
                lineTo(140f, 740f)
                lineTo(439f, 740f)
                quadTo(441f, 756f, 445f, 771f)
                quadTo(449f, 786f, 454f, 800f)
                close()
                moveTo(685f, 897f)
                lineTo(680f, 849f)
                quadTo(659f, 843f, 640f, 832f)
                quadTo(621f, 821f, 605f, 806f)
                lineTo(563f, 826f)
                lineTo(528f, 772f)
                lineTo(566f, 742f)
                quadTo(560f, 722f, 560f, 700.5f)
                quadTo(560f, 679f, 566f, 659f)
                lineTo(528f, 629f)
                lineTo(563f, 574f)
                lineTo(605f, 594f)
                quadTo(622f, 580f, 640.5f, 569f)
                quadTo(659f, 558f, 680f, 552f)
                lineTo(685f, 503f)
                lineTo(745f, 503f)
                lineTo(751f, 552f)
                quadTo(772f, 558f, 790.5f, 569f)
                quadTo(809f, 580f, 826f, 594f)
                lineTo(868f, 574f)
                lineTo(903f, 629f)
                lineTo(865f, 659f)
                quadTo(871f, 679f, 871f, 700.5f)
                quadTo(871f, 722f, 865f, 742f)
                lineTo(903f, 772f)
                lineTo(868f, 826f)
                lineTo(826f, 806f)
                quadTo(810f, 821f, 791f, 832f)
                quadTo(772f, 843f, 751f, 849f)
                lineTo(745f, 897f)
                lineTo(685f, 897f)
                close()
                moveTo(787f, 772f)
                quadTo(817f, 742f, 817f, 700f)
                quadTo(817f, 658f, 787f, 628f)
                quadTo(757f, 598f, 715f, 598f)
                quadTo(673f, 598f, 643f, 628f)
                quadTo(613f, 658f, 613f, 700f)
                quadTo(613f, 742f, 643f, 772f)
                quadTo(673f, 802f, 715f, 802f)
                quadTo(757f, 802f, 787f, 772f)
                close()
            }
        }.build()
        return _CreditCardGear!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardGear: ImageVector? = null
