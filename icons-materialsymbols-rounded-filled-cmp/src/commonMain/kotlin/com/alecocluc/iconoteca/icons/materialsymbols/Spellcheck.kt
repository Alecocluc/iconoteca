package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Spellcheck: ImageVector
    get() {
        if (_Spellcheck != null) {
            return _Spellcheck!!
        }
        _Spellcheck = ImageVector.Builder(
            name = "Spellcheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(563f, 796f)
                lineTo(782f, 577f)
                quadTo(791f, 568f, 803f, 568f)
                quadTo(815f, 568f, 824f, 577f)
                quadTo(833f, 586f, 833f, 598f)
                quadTo(833f, 610f, 824f, 619f)
                lineTo(605f, 838f)
                quadTo(596f, 847f, 585f, 851f)
                quadTo(574f, 855f, 563f, 855f)
                quadTo(552f, 855f, 541f, 851f)
                quadTo(530f, 847f, 521f, 838f)
                lineTo(425f, 742f)
                quadTo(416f, 733f, 416f, 721f)
                quadTo(416f, 709f, 425f, 700f)
                quadTo(434f, 691f, 446f, 691f)
                quadTo(458f, 691f, 467f, 700f)
                lineTo(563f, 796f)
                close()
                moveTo(238f, 506f)
                lineTo(191f, 629f)
                quadTo(188f, 638f, 180f, 643f)
                quadTo(172f, 648f, 163f, 648f)
                quadTo(147f, 648f, 138.5f, 635f)
                quadTo(130f, 622f, 135f, 607f)
                lineTo(312f, 141f)
                quadTo(316f, 132f, 323.5f, 126.5f)
                quadTo(331f, 121f, 341f, 121f)
                lineTo(365f, 121f)
                quadTo(375f, 121f, 382.5f, 126.5f)
                quadTo(390f, 132f, 394f, 141f)
                lineTo(570f, 606f)
                quadTo(576f, 621f, 567f, 634.5f)
                quadTo(558f, 648f, 541f, 648f)
                quadTo(531f, 648f, 523f, 642.5f)
                quadTo(515f, 637f, 511f, 628f)
                lineTo(465f, 506f)
                lineTo(238f, 506f)
                close()
                moveTo(257f, 448f)
                lineTo(446f, 448f)
                lineTo(354f, 194f)
                lineTo(349f, 194f)
                lineTo(257f, 448f)
                close()
            }
        }.build()
        return _Spellcheck!!
    }

@Suppress("ObjectPropertyName")
private var _Spellcheck: ImageVector? = null
