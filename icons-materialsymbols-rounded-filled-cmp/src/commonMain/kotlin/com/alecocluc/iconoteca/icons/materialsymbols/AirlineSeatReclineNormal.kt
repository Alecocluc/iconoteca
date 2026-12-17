package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineSeatReclineNormal: ImageVector
    get() {
        if (_AirlineSeatReclineNormal != null) {
            return _AirlineSeatReclineNormal!!
        }
        _AirlineSeatReclineNormal = ImageVector.Builder(
            name = "AirlineSeatReclineNormal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(590f, 789f)
                lineTo(300f, 789f)
                quadTo(275.25f, 789f, 257.63f, 771.37f)
                quadTo(240f, 753.75f, 240f, 729f)
                lineTo(240f, 298f)
                quadTo(240f, 285.25f, 248.68f, 276.62f)
                quadTo(257.35f, 268f, 270.18f, 268f)
                quadTo(283f, 268f, 291.5f, 276.62f)
                quadTo(300f, 285.25f, 300f, 298f)
                lineTo(300f, 729f)
                lineTo(590f, 729f)
                quadTo(602.75f, 729f, 611.38f, 737.68f)
                quadTo(620f, 746.35f, 620f, 759.18f)
                quadTo(620f, 772f, 611.38f, 780.5f)
                quadTo(602.75f, 789f, 590f, 789f)
                close()
                moveTo(438f, 242f)
                quadTo(404f, 242f, 380.5f, 218.5f)
                quadTo(357f, 195f, 357f, 161f)
                quadTo(357f, 127f, 380.5f, 103.5f)
                quadTo(404f, 80f, 438f, 80f)
                quadTo(472f, 80f, 495.5f, 103.5f)
                quadTo(519f, 127f, 519f, 161f)
                quadTo(519f, 195f, 495.5f, 218.5f)
                quadTo(472f, 242f, 438f, 242f)
                close()
                moveTo(660f, 850f)
                lineTo(660f, 689f)
                lineTo(415f, 689f)
                quadTo(384.06f, 689f, 362.03f, 667.26f)
                quadTo(340f, 645.52f, 340f, 615f)
                lineTo(340f, 387f)
                quadTo(340f, 346.26f, 368.39f, 318.13f)
                quadTo(396.77f, 290f, 437.89f, 290f)
                quadTo(479f, 290f, 507.5f, 318.13f)
                quadTo(536f, 346.26f, 536f, 387f)
                lineTo(536f, 589f)
                lineTo(645f, 589f)
                quadTo(675.94f, 589f, 697.97f, 610.74f)
                quadTo(720f, 632.48f, 720f, 663f)
                lineTo(720f, 850f)
                quadTo(720f, 862.75f, 711.32f, 871.37f)
                quadTo(702.65f, 880f, 689.82f, 880f)
                quadTo(677f, 880f, 668.5f, 871.37f)
                quadTo(660f, 862.75f, 660f, 850f)
                close()
            }
        }.build()
        return _AirlineSeatReclineNormal!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatReclineNormal: ImageVector? = null
