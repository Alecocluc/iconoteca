package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileShare: ImageVector
    get() {
        if (_MobileShare != null) {
            return _MobileShare!!
        }
        _MobileShare = ImageVector.Builder(
            name = "MobileShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(523f, 510f)
                lineTo(491f, 542f)
                quadTo(482f, 551f, 482f, 563f)
                quadTo(482f, 575f, 491f, 584f)
                quadTo(500f, 593f, 512.5f, 593f)
                quadTo(525f, 593f, 534f, 584f)
                lineTo(617f, 501f)
                quadTo(622f, 496f, 624f, 490.87f)
                quadTo(626f, 485.73f, 626f, 479.87f)
                quadTo(626f, 474f, 624f, 469f)
                quadTo(622f, 464f, 617f, 459f)
                lineTo(533f, 375f)
                quadTo(524f, 366f, 511.8f, 366f)
                quadTo(499.61f, 366f, 491f, 375f)
                quadTo(482f, 384f, 482.5f, 396f)
                quadTo(483f, 408f, 491f, 417f)
                lineTo(523f, 450f)
                lineTo(380f, 450f)
                quadTo(355.25f, 450f, 337.63f, 467.62f)
                quadTo(320f, 485.25f, 320f, 510f)
                lineTo(320f, 600f)
                quadTo(320f, 612.75f, 328.68f, 621.37f)
                quadTo(337.35f, 630f, 350.18f, 630f)
                quadTo(363f, 630f, 371.5f, 621.37f)
                quadTo(380f, 612.75f, 380f, 600f)
                lineTo(380f, 510f)
                lineTo(523f, 510f)
                close()
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileShare!!
    }

@Suppress("ObjectPropertyName")
private var _MobileShare: ImageVector? = null
