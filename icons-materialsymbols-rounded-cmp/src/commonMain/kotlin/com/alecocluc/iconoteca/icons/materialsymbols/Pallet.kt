package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Pallet: ImageVector
    get() {
        if (_Pallet != null) {
            return _Pallet!!
        }
        _Pallet = ImageVector.Builder(
            name = "Pallet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 860f)
                quadTo(160f, 872.75f, 151.38f, 881.37f)
                quadTo(142.75f, 890f, 130f, 890f)
                lineTo(110f, 890f)
                quadTo(97.25f, 890f, 88.63f, 881.37f)
                quadTo(80f, 872.75f, 80f, 860f)
                lineTo(80f, 830f)
                quadTo(80f, 817.25f, 88.63f, 808.62f)
                quadTo(97.25f, 800f, 110f, 800f)
                lineTo(850f, 800f)
                quadTo(862.75f, 800f, 871.38f, 808.62f)
                quadTo(880f, 817.25f, 880f, 830f)
                lineTo(880f, 860f)
                quadTo(880f, 872.75f, 871.38f, 881.37f)
                quadTo(862.75f, 890f, 850f, 890f)
                lineTo(830f, 890f)
                quadTo(817.25f, 890f, 808.63f, 881.37f)
                quadTo(800f, 872.75f, 800f, 860f)
                lineTo(800f, 840f)
                lineTo(520f, 840f)
                lineTo(520f, 860f)
                quadTo(520f, 872.75f, 511.38f, 881.37f)
                quadTo(502.75f, 890f, 490f, 890f)
                lineTo(470f, 890f)
                quadTo(457.25f, 890f, 448.63f, 881.37f)
                quadTo(440f, 872.75f, 440f, 860f)
                lineTo(440f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(230f, 640f)
                quadTo(217.25f, 640f, 208.63f, 631.37f)
                quadTo(200f, 622.75f, 200f, 610f)
                lineTo(200f, 110f)
                quadTo(200f, 97.25f, 208.63f, 88.62f)
                quadTo(217.25f, 80f, 230f, 80f)
                lineTo(730f, 80f)
                quadTo(742.75f, 80f, 751.38f, 88.62f)
                quadTo(760f, 97.25f, 760f, 110f)
                lineTo(760f, 620f)
                quadTo(760f, 628.5f, 754.25f, 634.25f)
                quadTo(748.5f, 640f, 740f, 640f)
                lineTo(230f, 640f)
                close()
                moveTo(240f, 600f)
                lineTo(720f, 600f)
                lineTo(720f, 120f)
                lineTo(240f, 120f)
                lineTo(240f, 600f)
                close()
                moveTo(580f, 300f)
                quadTo(588.5f, 300f, 594.25f, 294f)
                quadTo(600f, 288f, 600f, 280f)
                quadTo(600f, 272f, 594.25f, 266f)
                quadTo(588.5f, 260f, 580f, 260f)
                lineTo(380f, 260f)
                quadTo(371.5f, 260f, 365.75f, 266f)
                quadTo(360f, 272f, 360f, 280f)
                quadTo(360f, 288f, 365.75f, 294f)
                quadTo(371.5f, 300f, 380f, 300f)
                lineTo(580f, 300f)
                close()
                moveTo(240f, 600f)
                lineTo(240f, 120f)
                lineTo(240f, 600f)
                close()
            }
        }.build()
        return _Pallet!!
    }

@Suppress("ObjectPropertyName")
private var _Pallet: ImageVector? = null
