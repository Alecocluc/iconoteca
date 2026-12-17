package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Neurology: ImageVector
    get() {
        if (_Neurology != null) {
            return _Neurology!!
        }
        _Neurology = ImageVector.Builder(
            name = "Neurology",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(575f, 840f)
                quadTo(555f, 840f, 539.5f, 835.5f)
                quadTo(524f, 831f, 510f, 823f)
                lineTo(510f, 137f)
                quadTo(524f, 129f, 539f, 124.5f)
                quadTo(554f, 120f, 573f, 120f)
                quadTo(623f, 120f, 659f, 155.5f)
                quadTo(695f, 191f, 698f, 242f)
                quadTo(756f, 247f, 798f, 290.5f)
                quadTo(840f, 334f, 840f, 395f)
                quadTo(840f, 418f, 834f, 438.5f)
                quadTo(828f, 459f, 817f, 477f)
                quadTo(828f, 497f, 834f, 519f)
                quadTo(840f, 541f, 840f, 562f)
                quadTo(840f, 626f, 800.5f, 668.5f)
                quadTo(761f, 711f, 702f, 716f)
                quadTo(697f, 764f, 661f, 802f)
                quadTo(625f, 840f, 575f, 840f)
                close()
                moveTo(385f, 840f)
                quadTo(334f, 840f, 298.5f, 802f)
                quadTo(263f, 764f, 258f, 716f)
                quadTo(199f, 711f, 159.5f, 666.5f)
                quadTo(120f, 622f, 120f, 558f)
                quadTo(120f, 536f, 125.5f, 515.5f)
                quadTo(131f, 495f, 142f, 476f)
                quadTo(131f, 458f, 125.5f, 438f)
                quadTo(120f, 418f, 120f, 395f)
                quadTo(120f, 335f, 161.5f, 292f)
                quadTo(203f, 249f, 260f, 242f)
                quadTo(262f, 191f, 298.5f, 155.5f)
                quadTo(335f, 120f, 386f, 120f)
                quadTo(405f, 120f, 420.5f, 124.5f)
                quadTo(436f, 129f, 450f, 137f)
                lineTo(450f, 823f)
                quadTo(436f, 831f, 420.5f, 835.5f)
                quadTo(405f, 840f, 385f, 840f)
                close()
            }
        }.build()
        return _Neurology!!
    }

@Suppress("ObjectPropertyName")
private var _Neurology: ImageVector? = null
