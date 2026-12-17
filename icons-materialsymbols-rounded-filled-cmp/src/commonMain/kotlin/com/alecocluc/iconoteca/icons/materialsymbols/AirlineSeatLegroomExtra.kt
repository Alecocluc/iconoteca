package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineSeatLegroomExtra: ImageVector
    get() {
        if (_AirlineSeatLegroomExtra != null) {
            return _AirlineSeatLegroomExtra!!
        }
        _AirlineSeatLegroomExtra = ImageVector.Builder(
            name = "AirlineSeatLegroomExtra",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 680f)
                lineTo(140f, 680f)
                quadTo(115.25f, 680f, 97.63f, 662.37f)
                quadTo(80f, 644.75f, 80f, 620f)
                lineTo(80f, 150f)
                quadTo(80f, 137.25f, 88.68f, 128.62f)
                quadTo(97.35f, 120f, 110.18f, 120f)
                quadTo(123f, 120f, 131.5f, 128.62f)
                quadTo(140f, 137.25f, 140f, 150f)
                lineTo(140f, 620f)
                lineTo(490f, 620f)
                quadTo(502.75f, 620f, 511.38f, 628.68f)
                quadTo(520f, 637.35f, 520f, 650.18f)
                quadTo(520f, 663f, 511.38f, 671.5f)
                quadTo(502.75f, 680f, 490f, 680f)
                close()
                moveTo(606f, 550f)
                lineTo(340f, 550f)
                quadTo(295f, 550f, 262.5f, 517.5f)
                quadTo(230f, 485f, 230f, 440f)
                lineTo(230f, 150f)
                quadTo(230f, 137.25f, 238.63f, 128.62f)
                quadTo(247.25f, 120f, 260f, 120f)
                lineTo(420f, 120f)
                quadTo(432.75f, 120f, 441.38f, 128.62f)
                quadTo(450f, 137.25f, 450f, 150f)
                lineTo(450f, 370f)
                lineTo(580f, 370f)
                quadTo(600.36f, 370f, 617.18f, 381f)
                quadTo(634f, 392f, 643f, 410f)
                lineTo(789f, 710f)
                lineTo(847f, 684f)
                quadTo(866f, 676f, 885.5f, 681f)
                quadTo(905f, 686f, 916f, 706f)
                quadTo(927f, 725f, 919.78f, 744.93f)
                quadTo(912.55f, 764.86f, 893f, 774f)
                lineTo(774f, 828f)
                quadTo(763f, 833f, 751f, 829f)
                quadTo(739f, 825f, 734f, 814f)
                lineTo(606f, 550f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomExtra: ImageVector? = null
