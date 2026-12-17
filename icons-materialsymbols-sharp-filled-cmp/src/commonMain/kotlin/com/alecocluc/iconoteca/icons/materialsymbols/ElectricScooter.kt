package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ElectricScooter: ImageVector
    get() {
        if (_ElectricScooter != null) {
            return _ElectricScooter!!
        }
        _ElectricScooter = ImageVector.Builder(
            name = "ElectricScooter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(191f, 720f)
                quadTo(145f, 720f, 112.5f, 687.5f)
                quadTo(80f, 655f, 80f, 609f)
                quadTo(80f, 563f, 112.5f, 530.5f)
                quadTo(145f, 498f, 191f, 498f)
                quadTo(229f, 498f, 260f, 519f)
                quadTo(291f, 540f, 299f, 576f)
                lineTo(539f, 576f)
                quadTo(547f, 504f, 596f, 451.5f)
                quadTo(645f, 399f, 717f, 386f)
                lineTo(654f, 100f)
                lineTo(496f, 100f)
                lineTo(496f, 40f)
                lineTo(704f, 40f)
                lineTo(791f, 434f)
                lineTo(769f, 434f)
                quadTo(697f, 434f, 646f, 485.5f)
                quadTo(595f, 537f, 595f, 609f)
                lineTo(595f, 636f)
                lineTo(299f, 636f)
                quadTo(291f, 674f, 260f, 697f)
                quadTo(229f, 720f, 191f, 720f)
                close()
                moveTo(690.5f, 687.5f)
                quadTo(658f, 655f, 658f, 609f)
                quadTo(658f, 563f, 690.5f, 530.5f)
                quadTo(723f, 498f, 769f, 498f)
                quadTo(815f, 498f, 847.5f, 530.5f)
                quadTo(880f, 563f, 880f, 609f)
                quadTo(880f, 655f, 847.5f, 687.5f)
                quadTo(815f, 720f, 769f, 720f)
                quadTo(723f, 720f, 690.5f, 687.5f)
                close()
                moveTo(523f, 920f)
                lineTo(294f, 803f)
                lineTo(444f, 803f)
                lineTo(444f, 724f)
                lineTo(673f, 842f)
                lineTo(523f, 842f)
                lineTo(523f, 920f)
                close()
            }
        }.build()
        return _ElectricScooter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricScooter: ImageVector? = null
