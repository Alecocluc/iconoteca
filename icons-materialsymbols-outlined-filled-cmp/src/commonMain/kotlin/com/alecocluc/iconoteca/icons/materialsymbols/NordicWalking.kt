package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NordicWalking: ImageVector
    get() {
        if (_NordicWalking != null) {
            return _NordicWalking!!
        }
        _NordicWalking = ImageVector.Builder(
            name = "NordicWalking",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 920f)
                lineTo(248f, 570f)
                lineTo(289f, 570f)
                lineTo(209f, 920f)
                lineTo(168f, 920f)
                close()
                moveTo(278f, 920f)
                lineTo(395f, 331f)
                lineTo(293f, 377f)
                lineTo(293f, 510f)
                lineTo(233f, 510f)
                lineTo(233f, 337f)
                lineTo(424f, 256f)
                quadTo(450f, 245f, 483.5f, 250f)
                quadTo(517f, 255f, 534f, 281f)
                lineTo(576f, 347f)
                quadTo(602f, 389f, 648.5f, 419.5f)
                quadTo(695f, 450f, 753f, 450f)
                lineTo(753f, 510f)
                quadTo(686f, 510f, 632f, 479f)
                quadTo(578f, 448f, 536f, 388f)
                lineTo(495f, 544f)
                lineTo(587f, 627f)
                lineTo(587f, 920f)
                lineTo(527f, 920f)
                lineTo(527f, 680f)
                lineTo(419f, 582f)
                lineTo(340f, 920f)
                lineTo(278f, 920f)
                close()
                moveTo(540f, 213f)
                quadTo(510f, 213f, 488.5f, 191.5f)
                quadTo(467f, 170f, 467f, 140f)
                quadTo(467f, 110f, 488.5f, 88.5f)
                quadTo(510f, 67f, 540f, 67f)
                quadTo(570f, 67f, 591.5f, 88.5f)
                quadTo(613f, 110f, 613f, 140f)
                quadTo(613f, 170f, 591.5f, 191.5f)
                quadTo(570f, 213f, 540f, 213f)
                close()
                moveTo(713f, 920f)
                lineTo(713f, 570f)
                lineTo(753f, 570f)
                lineTo(753f, 920f)
                lineTo(713f, 920f)
                close()
            }
        }.build()
        return _NordicWalking!!
    }

@Suppress("ObjectPropertyName")
private var _NordicWalking: ImageVector? = null
