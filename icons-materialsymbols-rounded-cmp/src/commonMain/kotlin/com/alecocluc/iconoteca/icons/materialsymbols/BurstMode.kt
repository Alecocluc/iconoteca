package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BurstMode: ImageVector
    get() {
        if (_BurstMode != null) {
            return _BurstMode!!
        }
        _BurstMode = ImageVector.Builder(
            name = "BurstMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 730f)
                lineTo(40f, 230f)
                quadTo(40f, 217.25f, 48.68f, 208.62f)
                quadTo(57.35f, 200f, 70.18f, 200f)
                quadTo(83f, 200f, 91.5f, 208.62f)
                quadTo(100f, 217.25f, 100f, 230f)
                lineTo(100f, 730f)
                quadTo(100f, 742.75f, 91.32f, 751.37f)
                quadTo(82.65f, 760f, 69.82f, 760f)
                quadTo(57f, 760f, 48.5f, 751.37f)
                quadTo(40f, 742.75f, 40f, 730f)
                close()
                moveTo(200f, 730f)
                lineTo(200f, 230f)
                quadTo(200f, 217.25f, 208.68f, 208.62f)
                quadTo(217.35f, 200f, 230.18f, 200f)
                quadTo(243f, 200f, 251.5f, 208.62f)
                quadTo(260f, 217.25f, 260f, 230f)
                lineTo(260f, 730f)
                quadTo(260f, 742.75f, 251.32f, 751.37f)
                quadTo(242.65f, 760f, 229.82f, 760f)
                quadTo(217f, 760f, 208.5f, 751.37f)
                quadTo(200f, 742.75f, 200f, 730f)
                close()
                moveTo(420f, 760f)
                quadTo(396f, 760f, 378f, 742f)
                quadTo(360f, 724f, 360f, 700f)
                lineTo(360f, 260f)
                quadTo(360f, 236f, 378f, 218f)
                quadTo(396f, 200f, 420f, 200f)
                lineTo(860f, 200f)
                quadTo(884f, 200f, 902f, 218f)
                quadTo(920f, 236f, 920f, 260f)
                lineTo(920f, 700f)
                quadTo(920f, 724f, 902f, 742f)
                quadTo(884f, 760f, 860f, 760f)
                lineTo(420f, 760f)
                close()
                moveTo(420f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 260f)
                lineTo(420f, 260f)
                lineTo(420f, 700f)
                close()
                moveTo(620f, 580f)
                lineTo(571f, 514f)
                quadTo(566f, 508f, 559f, 508f)
                quadTo(552f, 508f, 547f, 514f)
                lineTo(498f, 579f)
                quadTo(493f, 587f, 497f, 595f)
                quadTo(501f, 603f, 510f, 603f)
                lineTo(774f, 603f)
                quadTo(782.5f, 603f, 786.75f, 595f)
                quadTo(791f, 587f, 786f, 579f)
                lineTo(716f, 486f)
                quadTo(711f, 480f, 704f, 480f)
                quadTo(697f, 480f, 692f, 486f)
                lineTo(620f, 580f)
                close()
                moveTo(420f, 700f)
                lineTo(420f, 260f)
                lineTo(420f, 700f)
                close()
            }
        }.build()
        return _BurstMode!!
    }

@Suppress("ObjectPropertyName")
private var _BurstMode: ImageVector? = null
