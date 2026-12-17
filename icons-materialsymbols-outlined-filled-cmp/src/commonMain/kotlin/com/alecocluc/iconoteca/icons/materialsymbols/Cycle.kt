package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Cycle: ImageVector
    get() {
        if (_Cycle != null) {
            return _Cycle!!
        }
        _Cycle = ImageVector.Builder(
            name = "Cycle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 860f)
                quadTo(233f, 820f, 156.5f, 717f)
                quadTo(80f, 614f, 80f, 480f)
                quadTo(80f, 448f, 84.5f, 416f)
                quadTo(89f, 384f, 100f, 353f)
                lineTo(36f, 390f)
                lineTo(6f, 339f)
                lineTo(179f, 239f)
                lineTo(279f, 411f)
                lineTo(227f, 441f)
                lineTo(169f, 342f)
                quadTo(155f, 375f, 147.5f, 409.5f)
                quadTo(140f, 444f, 140f, 480f)
                quadTo(140f, 596f, 208.5f, 685.5f)
                quadTo(277f, 775f, 383f, 807f)
                lineTo(352f, 860f)
                close()
                moveTo(640f, 340f)
                lineTo(640f, 280f)
                lineTo(755f, 280f)
                quadTo(707f, 214f, 634.5f, 177f)
                quadTo(562f, 140f, 480f, 140f)
                quadTo(411f, 140f, 351.5f, 165f)
                quadTo(292f, 190f, 246f, 234f)
                lineTo(215f, 180f)
                quadTo(269f, 133f, 336.5f, 106.5f)
                quadTo(404f, 80f, 480f, 80f)
                quadTo(568f, 80f, 645.5f, 115.5f)
                quadTo(723f, 151f, 780f, 216f)
                lineTo(780f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 340f)
                lineTo(640f, 340f)
                close()
                moveTo(595f, 960f)
                lineTo(422f, 860f)
                lineTo(522f, 688f)
                lineTo(573f, 718f)
                lineTo(515f, 819f)
                quadTo(645f, 806f, 732.5f, 709f)
                quadTo(820f, 612f, 820f, 480f)
                quadTo(820f, 459f, 817.5f, 439.5f)
                quadTo(815f, 420f, 810f, 400f)
                lineTo(872f, 400f)
                quadTo(876f, 420f, 878f, 440f)
                quadTo(880f, 460f, 880f, 480f)
                quadTo(880f, 623f, 790.5f, 733f)
                quadTo(701f, 843f, 562f, 872f)
                lineTo(625f, 909f)
                lineTo(595f, 960f)
                close()
            }
        }.build()
        return _Cycle!!
    }

@Suppress("ObjectPropertyName")
private var _Cycle: ImageVector? = null
