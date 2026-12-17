package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NightShelter: ImageVector
    get() {
        if (_NightShelter != null) {
            return _NightShelter!!
        }
        _NightShelter = ImageVector.Builder(
            name = "NightShelter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(459.68f, 135f, 479.84f, 135f)
                quadTo(500f, 135f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
                moveTo(320f, 660f)
                lineTo(640f, 660f)
                lineTo(640f, 700f)
                quadTo(640f, 708f, 646f, 714f)
                quadTo(652f, 720f, 660f, 720f)
                quadTo(668f, 720f, 674f, 714f)
                quadTo(680f, 708f, 680f, 700f)
                lineTo(680f, 560f)
                quadTo(680f, 527f, 656.5f, 503.5f)
                quadTo(633f, 480f, 600f, 480f)
                lineTo(490f, 480f)
                quadTo(477.25f, 480f, 468.63f, 488.62f)
                quadTo(460f, 497.25f, 460f, 510f)
                lineTo(460f, 620f)
                lineTo(320f, 620f)
                lineTo(320f, 460f)
                quadTo(320f, 452f, 314f, 446f)
                quadTo(308f, 440f, 300f, 440f)
                quadTo(292f, 440f, 286f, 446f)
                quadTo(280f, 452f, 280f, 460f)
                lineTo(280f, 700f)
                quadTo(280f, 708f, 286f, 714f)
                quadTo(292f, 720f, 300f, 720f)
                quadTo(308f, 720f, 314f, 714f)
                quadTo(320f, 708f, 320f, 700f)
                lineTo(320f, 660f)
                close()
                moveTo(425.5f, 585.5f)
                quadTo(440f, 571f, 440f, 550f)
                quadTo(440f, 529f, 425.5f, 514.5f)
                quadTo(411f, 500f, 390f, 500f)
                quadTo(369f, 500f, 354.5f, 514.5f)
                quadTo(340f, 529f, 340f, 550f)
                quadTo(340f, 571f, 354.5f, 585.5f)
                quadTo(369f, 600f, 390f, 600f)
                quadTo(411f, 600f, 425.5f, 585.5f)
                close()
            }
        }.build()
        return _NightShelter!!
    }

@Suppress("ObjectPropertyName")
private var _NightShelter: ImageVector? = null
