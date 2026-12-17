package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.House: ImageVector
    get() {
        if (_House != null) {
            return _House!!
        }
        _House = ImageVector.Builder(
            name = "House",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 800f)
                quadTo(236.25f, 800f, 218.63f, 782.37f)
                quadTo(201f, 764.75f, 201f, 740f)
                lineTo(201f, 408f)
                lineTo(99f, 485f)
                quadTo(88.96f, 493f, 77.48f, 491.5f)
                quadTo(66f, 490f, 58f, 480f)
                quadTo(50f, 470f, 52f, 458f)
                quadTo(54f, 446f, 64f, 438f)
                lineTo(444f, 148f)
                quadTo(452f, 142f, 461f, 138.5f)
                quadTo(470f, 135f, 480f, 135f)
                quadTo(490f, 135f, 499f, 138.5f)
                quadTo(508f, 142f, 516f, 148f)
                lineTo(658f, 256f)
                lineTo(658f, 210f)
                quadTo(658f, 189.17f, 672.62f, 174.58f)
                quadTo(687.24f, 160f, 708.12f, 160f)
                quadTo(729f, 160f, 743.5f, 174.58f)
                quadTo(758f, 189.17f, 758f, 210f)
                lineTo(758f, 332f)
                lineTo(896f, 438f)
                quadTo(906f, 446f, 907.5f, 458f)
                quadTo(909f, 470f, 901f, 480f)
                quadTo(893f, 490f, 881.52f, 491.5f)
                quadTo(870.04f, 493f, 860f, 485f)
                lineTo(758f, 407f)
                lineTo(758f, 740f)
                quadTo(758f, 764.75f, 740.38f, 782.37f)
                quadTo(722.75f, 800f, 698f, 800f)
                lineTo(630f, 800f)
                quadTo(605.25f, 800f, 587.63f, 782.37f)
                quadTo(570f, 764.75f, 570f, 740f)
                lineTo(570f, 620f)
                quadTo(570f, 595.25f, 552.38f, 577.62f)
                quadTo(534.75f, 560f, 510f, 560f)
                lineTo(450f, 560f)
                quadTo(425.25f, 560f, 407.63f, 577.62f)
                quadTo(390f, 595.25f, 390f, 620f)
                lineTo(390f, 740f)
                quadTo(390f, 764.75f, 372.38f, 782.37f)
                quadTo(354.75f, 800f, 330f, 800f)
                lineTo(261f, 800f)
                close()
                moveTo(395f, 390f)
                lineTo(565f, 390f)
                quadTo(565f, 357f, 539.5f, 335.5f)
                quadTo(514f, 314f, 480f, 314f)
                quadTo(446f, 314f, 420.5f, 335.34f)
                quadTo(395f, 356.68f, 395f, 390f)
                close()
            }
        }.build()
        return _House!!
    }

@Suppress("ObjectPropertyName")
private var _House: ImageVector? = null
