package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Circles: ImageVector
    get() {
        if (_Circles != null) {
            return _Circles!!
        }
        _Circles = ImageVector.Builder(
            name = "Circles",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 880f)
                quadTo(364f, 880f, 298.5f, 852f)
                quadTo(233f, 824f, 184.5f, 775.5f)
                quadTo(136f, 727f, 108f, 661.5f)
                quadTo(80f, 596f, 80f, 522f)
                quadTo(80f, 409f, 143f, 315.5f)
                quadTo(206f, 222f, 313f, 184f)
                quadTo(335f, 176f, 354.5f, 188.5f)
                quadTo(374f, 201f, 379.24f, 223.96f)
                quadTo(384f, 245f, 372f, 264f)
                quadTo(360f, 283f, 339f, 291f)
                quadTo(269f, 320f, 227f, 383.5f)
                quadTo(185f, 447f, 185f, 522f)
                quadTo(185f, 628f, 258.5f, 701.5f)
                quadTo(332f, 775f, 438f, 775f)
                quadTo(515f, 775f, 580f, 733.5f)
                quadTo(645f, 692f, 674f, 620f)
                quadTo(682f, 600f, 699.5f, 587.5f)
                quadTo(717f, 575f, 737.18f, 579.71f)
                quadTo(760f, 585f, 772f, 604f)
                quadTo(784f, 623f, 776f, 643f)
                quadTo(738f, 751f, 645f, 815.5f)
                quadTo(552f, 880f, 438f, 880f)
                close()
                moveTo(685f, 40f)
                quadTo(782.5f, 40f, 850.75f, 108.35f)
                quadTo(919f, 176.71f, 919f, 274.35f)
                quadTo(919f, 372f, 850.65f, 440.5f)
                quadTo(782.29f, 509f, 684.65f, 509f)
                quadTo(587f, 509f, 518.5f, 440.46f)
                quadTo(450f, 371.92f, 450f, 274f)
                quadTo(450f, 176.5f, 518.54f, 108.25f)
                quadTo(587.08f, 40f, 685f, 40f)
                close()
                moveTo(684.5f, 404f)
                quadTo(736f, 404f, 775f, 365f)
                quadTo(814f, 326f, 814f, 274.5f)
                quadTo(814f, 223f, 775f, 184f)
                quadTo(736f, 145f, 684.5f, 145f)
                quadTo(633f, 145f, 594f, 184f)
                quadTo(555f, 223f, 555f, 274.5f)
                quadTo(555f, 326f, 594f, 365f)
                quadTo(633f, 404f, 684.5f, 404f)
                close()
                moveTo(685f, 274f)
                close()
                moveTo(439f, 523f)
                close()
            }
        }.build()
        return _Circles!!
    }

@Suppress("ObjectPropertyName")
private var _Circles: ImageVector? = null
