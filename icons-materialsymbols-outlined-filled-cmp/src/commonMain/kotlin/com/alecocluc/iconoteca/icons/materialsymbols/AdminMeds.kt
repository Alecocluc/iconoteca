package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AdminMeds: ImageVector
    get() {
        if (_AdminMeds != null) {
            return _AdminMeds!!
        }
        _AdminMeds = ImageVector.Builder(
            name = "AdminMeds",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(321f, 638f)
                quadTo(353f, 670f, 396.5f, 670.5f)
                quadTo(440f, 671f, 472f, 639f)
                lineTo(534f, 577f)
                lineTo(383f, 426f)
                lineTo(321f, 488f)
                quadTo(290f, 519f, 290f, 563f)
                quadTo(290f, 607f, 321f, 638f)
                close()
                moveTo(639f, 322f)
                quadTo(607f, 291f, 563.5f, 290f)
                quadTo(520f, 289f, 488f, 321f)
                lineTo(425f, 384f)
                lineTo(576f, 535f)
                lineTo(639f, 472f)
                quadTo(671f, 440f, 670.5f, 397f)
                quadTo(670f, 354f, 639f, 322f)
                close()
                moveTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(385f, 120f)
                quadTo(390f, 85f, 417f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543f, 62.5f)
                quadTo(570f, 85f, 575f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 805f, 822.5f, 822.5f)
                quadTo(805f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(504.5f, 152.5f)
                quadTo(515f, 142f, 515f, 128f)
                quadTo(515f, 114f, 504.5f, 103.5f)
                quadTo(494f, 93f, 480f, 93f)
                quadTo(466f, 93f, 455.5f, 103.5f)
                quadTo(445f, 114f, 445f, 128f)
                quadTo(445f, 142f, 455.5f, 152.5f)
                quadTo(466f, 163f, 480f, 163f)
                quadTo(494f, 163f, 504.5f, 152.5f)
                close()
            }
        }.build()
        return _AdminMeds!!
    }

@Suppress("ObjectPropertyName")
private var _AdminMeds: ImageVector? = null
