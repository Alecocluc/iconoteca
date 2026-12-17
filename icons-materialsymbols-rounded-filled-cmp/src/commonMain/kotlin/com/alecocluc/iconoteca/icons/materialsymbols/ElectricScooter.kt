package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ElectricScooter: ImageVector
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
                lineTo(526f, 100f)
                quadTo(513f, 100f, 504.5f, 91.5f)
                quadTo(496f, 83f, 496f, 70f)
                quadTo(496f, 57f, 504.5f, 48.5f)
                quadTo(513f, 40f, 526f, 40f)
                lineTo(656f, 40f)
                quadTo(677f, 40f, 693.5f, 53f)
                quadTo(710f, 66f, 715f, 87f)
                lineTo(786f, 413f)
                quadTo(788f, 421f, 782.5f, 427.5f)
                quadTo(777f, 434f, 769f, 434f)
                quadTo(702f, 434f, 651.5f, 479.5f)
                quadTo(601f, 525f, 596f, 590f)
                quadTo(594f, 609f, 582f, 622.5f)
                quadTo(570f, 636f, 552f, 636f)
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
                moveTo(523f, 842f)
                lineTo(523f, 895f)
                quadTo(523f, 903f, 516f, 908f)
                quadTo(509f, 913f, 501f, 909f)
                lineTo(322f, 817f)
                quadTo(317f, 814f, 318f, 808.5f)
                quadTo(319f, 803f, 325f, 803f)
                lineTo(444f, 803f)
                lineTo(444f, 749f)
                quadTo(444f, 741f, 451f, 736f)
                quadTo(458f, 731f, 466f, 735f)
                lineTo(646f, 828f)
                quadTo(651f, 831f, 649.5f, 836.5f)
                quadTo(648f, 842f, 642f, 842f)
                lineTo(523f, 842f)
                close()
            }
        }.build()
        return _ElectricScooter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricScooter: ImageVector? = null
