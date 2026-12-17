package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyPound: ImageVector
    get() {
        if (_CurrencyPound != null) {
            return _CurrencyPound!!
        }
        _CurrencyPound = ImageVector.Builder(
            name = "CurrencyPound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                lineTo(240f, 776f)
                quadTo(266f, 760f, 287f, 740.5f)
                quadTo(308f, 721f, 323f, 699f)
                quadTo(338f, 677f, 346f, 652f)
                quadTo(354f, 627f, 354f, 600f)
                quadTo(354f, 587f, 352.5f, 575f)
                quadTo(351f, 563f, 348f, 550f)
                lineTo(240f, 550f)
                lineTo(240f, 490f)
                lineTo(318f, 490f)
                quadTo(279f, 436f, 264.5f, 394.5f)
                quadTo(250f, 353f, 250f, 310f)
                quadTo(250f, 222f, 311f, 161f)
                quadTo(372f, 100f, 460f, 100f)
                quadTo(525f, 100f, 577.5f, 132.5f)
                quadTo(630f, 165f, 655f, 220f)
                lineTo(600f, 243f)
                quadTo(582f, 205f, 543.5f, 182.5f)
                quadTo(505f, 160f, 460f, 160f)
                quadTo(398f, 160f, 354f, 203.5f)
                quadTo(310f, 247f, 310f, 310f)
                quadTo(310f, 349f, 326f, 386.5f)
                quadTo(342f, 424f, 390f, 490f)
                lineTo(560f, 490f)
                lineTo(560f, 550f)
                lineTo(409f, 550f)
                quadTo(412f, 563f, 413f, 576f)
                quadTo(414f, 589f, 414f, 600f)
                quadTo(414f, 653f, 391f, 699f)
                quadTo(368f, 745f, 333f, 780f)
                lineTo(560f, 780f)
                quadTo(598f, 780f, 627f, 760f)
                quadTo(656f, 740f, 669f, 695f)
                lineTo(721f, 721f)
                quadTo(708f, 780f, 660.5f, 810f)
                quadTo(613f, 840f, 560f, 840f)
                lineTo(240f, 840f)
                close()
            }
        }.build()
        return _CurrencyPound!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyPound: ImageVector? = null
