package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PinRoad: ImageVector
    get() {
        if (_PinRoad != null) {
            return _PinRoad!!
        }
        _PinRoad = ImageVector.Builder(
            name = "PinRoad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(333f, 840f)
                lineTo(333f, 697f)
                lineTo(393f, 697f)
                lineTo(393f, 840f)
                lineTo(333f, 840f)
                close()
                moveTo(333f, 551f)
                lineTo(333f, 408f)
                lineTo(393f, 408f)
                lineTo(393f, 551f)
                lineTo(333f, 551f)
                close()
                moveTo(333f, 262f)
                lineTo(333f, 120f)
                lineTo(393f, 120f)
                lineTo(393f, 262f)
                lineTo(333f, 262f)
                close()
                moveTo(61f, 840f)
                lineTo(171f, 120f)
                lineTo(230f, 120f)
                lineTo(121f, 840f)
                lineTo(61f, 840f)
                close()
                moveTo(679.5f, 836.5f)
                quadTo(674f, 833f, 671f, 828f)
                lineTo(667.03f, 819f)
                quadTo(644.17f, 771f, 603.44f, 736.5f)
                quadTo(562.7f, 702f, 533.89f, 658f)
                quadTo(517f, 632f, 508.5f, 603.5f)
                quadTo(500f, 575f, 500f, 544f)
                quadTo(500f, 466f, 557f, 413.5f)
                quadTo(614f, 361f, 693f, 361f)
                quadTo(771f, 361f, 825.5f, 417f)
                quadTo(880f, 473f, 880f, 552f)
                quadTo(880f, 581f, 872f, 608f)
                quadTo(864f, 635f, 848f, 658f)
                quadTo(819f, 703f, 778f, 736.5f)
                quadTo(737f, 770f, 715f, 818.84f)
                lineTo(711f, 828f)
                quadTo(708f, 833f, 702.5f, 836.5f)
                quadTo(697f, 840f, 691f, 840f)
                quadTo(685f, 840f, 679.5f, 836.5f)
                close()
                moveTo(746.5f, 606.5f)
                quadTo(770f, 583f, 770f, 550f)
                quadTo(770f, 517f, 746.5f, 493.5f)
                quadTo(723f, 470f, 690f, 470f)
                quadTo(657f, 470f, 633.5f, 493.5f)
                quadTo(610f, 517f, 610f, 550f)
                quadTo(610f, 583f, 633.5f, 606.5f)
                quadTo(657f, 630f, 690f, 630f)
                quadTo(723f, 630f, 746.5f, 606.5f)
                close()
                moveTo(531f, 355f)
                lineTo(495f, 120f)
                lineTo(555f, 120f)
                lineTo(586f, 321f)
                quadTo(571f, 327.84f, 557.5f, 335.92f)
                quadTo(544f, 344f, 531f, 355f)
                close()
            }
        }.build()
        return _PinRoad!!
    }

@Suppress("ObjectPropertyName")
private var _PinRoad: ImageVector? = null
