package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Download: ImageVector
    get() {
        if (_Download != null) {
            return _Download!!
        }
        _Download = ImageVector.Builder(
            name = "Download",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469f, 633f)
                quadTo(464f, 631f, 459f, 626f)
                lineTo(308f, 475f)
                quadTo(299f, 465.73f, 299.5f, 453.36f)
                quadTo(300f, 441f, 308.61f, 432f)
                quadTo(318f, 423f, 330.5f, 423f)
                quadTo(343f, 423f, 352f, 432f)
                lineTo(450f, 531f)
                lineTo(450f, 190f)
                quadTo(450f, 177.25f, 458.68f, 168.62f)
                quadTo(467.35f, 160f, 480.18f, 160f)
                quadTo(493f, 160f, 501.5f, 168.62f)
                quadTo(510f, 177.25f, 510f, 190f)
                lineTo(510f, 531f)
                lineTo(609f, 432f)
                quadTo(617.8f, 423f, 629.9f, 423.5f)
                quadTo(642f, 424f, 651.39f, 433f)
                quadTo(660f, 442f, 660f, 454.5f)
                quadTo(660f, 467f, 651f, 476f)
                lineTo(501f, 626f)
                quadTo(496f, 631f, 490.87f, 633f)
                quadTo(485.73f, 635f, 479.87f, 635f)
                quadTo(474f, 635f, 469f, 633f)
                close()
                moveTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 627f)
                quadTo(160f, 614.25f, 168.68f, 605.62f)
                quadTo(177.35f, 597f, 190.18f, 597f)
                quadTo(203f, 597f, 211.5f, 605.62f)
                quadTo(220f, 614.25f, 220f, 627f)
                lineTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 627f)
                quadTo(740f, 614.25f, 748.68f, 605.62f)
                quadTo(757.35f, 597f, 770.18f, 597f)
                quadTo(783f, 597f, 791.5f, 605.62f)
                quadTo(800f, 614.25f, 800f, 627f)
                lineTo(800f, 740f)
                quadTo(800f, 764f, 782f, 782f)
                quadTo(764f, 800f, 740f, 800f)
                lineTo(220f, 800f)
                close()
            }
        }.build()
        return _Download!!
    }

@Suppress("ObjectPropertyName")
private var _Download: ImageVector? = null
