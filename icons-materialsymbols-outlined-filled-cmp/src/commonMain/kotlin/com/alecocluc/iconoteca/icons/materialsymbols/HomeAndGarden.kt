package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HomeAndGarden: ImageVector
    get() {
        if (_HomeAndGarden != null) {
            return _HomeAndGarden!!
        }
        _HomeAndGarden = ImageVector.Builder(
            name = "HomeAndGarden",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 400f)
                lineTo(76f, 464f)
                lineTo(40f, 416f)
                lineTo(480f, 79f)
                lineTo(920f, 416f)
                lineTo(886f, 462f)
                quadTo(845f, 434f, 796.5f, 429.5f)
                quadTo(748f, 425f, 700f, 448f)
                quadTo(643f, 422f, 586.5f, 432f)
                quadTo(530f, 442f, 486f, 486f)
                quadTo(442f, 530f, 432f, 586.5f)
                quadTo(422f, 643f, 448f, 700f)
                quadTo(437f, 725f, 432.5f, 750f)
                quadTo(428f, 775f, 430f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(700f, 883f)
                quadTo(656f, 913f, 609.5f, 910f)
                quadTo(563f, 907f, 528f, 872f)
                quadTo(493f, 837f, 490f, 790f)
                quadTo(487f, 743f, 517f, 700f)
                quadTo(487f, 656f, 490f, 609.5f)
                quadTo(493f, 563f, 528f, 528f)
                quadTo(563f, 493f, 610f, 490f)
                quadTo(657f, 487f, 700f, 517f)
                quadTo(744f, 487f, 790.5f, 490f)
                quadTo(837f, 493f, 872f, 528f)
                quadTo(907f, 563f, 910f, 610f)
                quadTo(913f, 657f, 883f, 700f)
                quadTo(913f, 744f, 910f, 790.5f)
                quadTo(907f, 837f, 872f, 872f)
                quadTo(837f, 907f, 790f, 910f)
                quadTo(743f, 913f, 700f, 883f)
                close()
                moveTo(728.5f, 728.5f)
                quadTo(740f, 717f, 740f, 700f)
                quadTo(740f, 683f, 728.5f, 671.5f)
                quadTo(717f, 660f, 700f, 660f)
                quadTo(683f, 660f, 671.5f, 671.5f)
                quadTo(660f, 683f, 660f, 700f)
                quadTo(660f, 717f, 671.5f, 728.5f)
                quadTo(683f, 740f, 700f, 740f)
                quadTo(717f, 740f, 728.5f, 728.5f)
                close()
            }
        }.build()
        return _HomeAndGarden!!
    }

@Suppress("ObjectPropertyName")
private var _HomeAndGarden: ImageVector? = null
