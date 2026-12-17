package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Subwoofer: ImageVector
    get() {
        if (_Subwoofer != null) {
            return _Subwoofer!!
        }
        _Subwoofer = ImageVector.Builder(
            name = "Subwoofer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 880f)
                lineTo(210f, 820f)
                lineTo(390f, 820f)
                lineTo(390f, 880f)
                lineTo(210f, 880f)
                close()
                moveTo(570f, 880f)
                lineTo(570f, 820f)
                lineTo(750f, 820f)
                lineTo(750f, 880f)
                lineTo(570f, 880f)
                close()
                moveTo(133f, 760f)
                lineTo(248f, 80f)
                lineTo(712f, 80f)
                lineTo(828f, 760f)
                lineTo(133f, 760f)
                close()
                moveTo(203f, 700f)
                lineTo(756f, 700f)
                lineTo(661f, 140f)
                lineTo(298f, 140f)
                lineTo(203f, 700f)
                close()
                moveTo(480f, 640f)
                quadTo(545f, 640f, 590f, 594.76f)
                quadTo(635f, 549.52f, 635f, 486f)
                quadTo(635f, 421f, 590f, 375.5f)
                quadTo(545f, 330f, 480.5f, 330f)
                quadTo(416f, 330f, 370.5f, 375.5f)
                quadTo(325f, 421f, 325f, 485.5f)
                quadTo(325f, 550f, 370.53f, 595f)
                quadTo(416.06f, 640f, 480f, 640f)
                close()
                moveTo(480.13f, 580f)
                quadTo(441f, 580f, 413f, 552.39f)
                quadTo(385f, 524.77f, 385f, 486f)
                quadTo(385f, 446.4f, 412.87f, 418.2f)
                quadTo(440.73f, 390f, 479.87f, 390f)
                quadTo(519f, 390f, 547f, 418.08f)
                quadTo(575f, 446.15f, 575f, 485.58f)
                quadTo(575f, 525f, 547.13f, 552.5f)
                quadTo(519.27f, 580f, 480.13f, 580f)
                close()
                moveTo(480.5f, 270f)
                quadTo(493f, 270f, 501.5f, 261.37f)
                quadTo(510f, 252.75f, 510f, 240f)
                quadTo(510f, 228f, 501.38f, 219f)
                quadTo(492.75f, 210f, 480f, 210f)
                quadTo(468f, 210f, 459f, 219f)
                quadTo(450f, 228f, 450f, 240.5f)
                quadTo(450f, 253f, 459f, 261.5f)
                quadTo(468f, 270f, 480.5f, 270f)
                close()
                moveTo(480f, 485f)
                close()
            }
        }.build()
        return _Subwoofer!!
    }

@Suppress("ObjectPropertyName")
private var _Subwoofer: ImageVector? = null
