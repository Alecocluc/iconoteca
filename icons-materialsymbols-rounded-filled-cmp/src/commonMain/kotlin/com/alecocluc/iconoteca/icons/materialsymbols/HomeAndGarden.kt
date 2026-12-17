package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HomeAndGarden: ImageVector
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
                moveTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                lineTo(160f, 400f)
                lineTo(100f, 446f)
                quadTo(90f, 454f, 78f, 452f)
                quadTo(66f, 450f, 58f, 440f)
                quadTo(50f, 430f, 52f, 418f)
                quadTo(54f, 406f, 64f, 398f)
                lineTo(444f, 107f)
                quadTo(452f, 101f, 461f, 98f)
                quadTo(470f, 95f, 480f, 95f)
                quadTo(490f, 95f, 499f, 98f)
                quadTo(508f, 101f, 516f, 107f)
                lineTo(861f, 371f)
                quadTo(877f, 383f, 871.5f, 402.5f)
                quadTo(866f, 422f, 846f, 424f)
                quadTo(808f, 429f, 771.5f, 430f)
                quadTo(735f, 431f, 700f, 448f)
                quadTo(643f, 422f, 586.5f, 432f)
                quadTo(530f, 442f, 486f, 486f)
                quadTo(442f, 530f, 432f, 586.5f)
                quadTo(422f, 643f, 448f, 700f)
                quadTo(439f, 719f, 435f, 737.5f)
                quadTo(431f, 756f, 430f, 775f)
                quadTo(429f, 786f, 422f, 793f)
                quadTo(415f, 800f, 405f, 800f)
                lineTo(220f, 800f)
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
