package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileSound: ImageVector
    get() {
        if (_MobileSound != null) {
            return _MobileSound!!
        }
        _MobileSound = ImageVector.Builder(
            name = "MobileSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 528f)
                lineTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 528f)
                close()
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 75.25f, 217.63f, 57.62f)
                quadTo(235.25f, 40f, 260f, 40f)
                lineTo(700f, 40f)
                quadTo(724.75f, 40f, 742.38f, 57.62f)
                quadTo(760f, 75.25f, 760f, 100f)
                lineTo(760f, 180f)
                lineTo(700f, 180f)
                lineTo(700f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                lineTo(700f, 860f)
                lineTo(700f, 780f)
                lineTo(760f, 780f)
                lineTo(760f, 860f)
                quadTo(760f, 885f, 742.38f, 902.5f)
                quadTo(724.75f, 920f, 700f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(667f, 603f)
                lineTo(625f, 561f)
                quadTo(642f, 544f, 651f, 522.5f)
                quadTo(660f, 501f, 660f, 478f)
                quadTo(660f, 455f, 651.5f, 433f)
                quadTo(643f, 411f, 626f, 394f)
                lineTo(667f, 352f)
                quadTo(692f, 377f, 706f, 409.38f)
                quadTo(720f, 441.76f, 720f, 476.88f)
                quadTo(720f, 512f, 706f, 545f)
                quadTo(692f, 578f, 667f, 603f)
                close()
                moveTo(751f, 687f)
                lineTo(710f, 645f)
                quadTo(743.38f, 611.77f, 761.69f, 568.88f)
                quadTo(780f, 526f, 780f, 478.5f)
                quadTo(780f, 431f, 760.5f, 388f)
                quadTo(741f, 345f, 703f, 316f)
                lineTo(749f, 270f)
                quadTo(792.97f, 311.17f, 816.48f, 365.09f)
                quadTo(840f, 419f, 840f, 479f)
                quadTo(840f, 539f, 817f, 592.55f)
                quadTo(794f, 646.11f, 751f, 687f)
                close()
            }
        }.build()
        return _MobileSound!!
    }

@Suppress("ObjectPropertyName")
private var _MobileSound: ImageVector? = null
