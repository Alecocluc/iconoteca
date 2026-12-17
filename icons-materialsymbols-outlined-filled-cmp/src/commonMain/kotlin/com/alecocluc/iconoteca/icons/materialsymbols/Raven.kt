package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Raven: ImageVector
    get() {
        if (_Raven != null) {
            return _Raven!!
        }
        _Raven = ImageVector.Builder(
            name = "Raven",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(391f, 716f)
                lineTo(324f, 877f)
                lineTo(269f, 854f)
                lineTo(329f, 709f)
                quadTo(219f, 685f, 149.5f, 597.5f)
                quadTo(80f, 510f, 80f, 398f)
                lineTo(80f, 233f)
                quadTo(80f, 169f, 125f, 124.5f)
                quadTo(170f, 80f, 234f, 80f)
                quadTo(251f, 80f, 267f, 84f)
                quadTo(283f, 88f, 299f, 95f)
                lineTo(533f, 192f)
                lineTo(387f, 246f)
                lineTo(387f, 322f)
                lineTo(717f, 532f)
                lineTo(398f, 532f)
                quadTo(353f, 532f, 320.5f, 503.5f)
                quadTo(288f, 475f, 288f, 432f)
                lineTo(228f, 432f)
                quadTo(228f, 500f, 278.5f, 546f)
                quadTo(329f, 592f, 398f, 592f)
                lineTo(812f, 592f)
                lineTo(840f, 610f)
                lineTo(880f, 800f)
                lineTo(800f, 800f)
                lineTo(762f, 716f)
                lineTo(552f, 716f)
                lineTo(552f, 880f)
                lineTo(492f, 880f)
                lineTo(492f, 716f)
                lineTo(391f, 716f)
                close()
                moveTo(212.5f, 212.5f)
                quadTo(204f, 221f, 204f, 234f)
                quadTo(204f, 247f, 212.5f, 255.5f)
                quadTo(221f, 264f, 234f, 264f)
                quadTo(247f, 264f, 255f, 255.5f)
                quadTo(263f, 247f, 263f, 234f)
                quadTo(263f, 221f, 255f, 212.5f)
                quadTo(247f, 204f, 234f, 204f)
                quadTo(221f, 204f, 212.5f, 212.5f)
                close()
            }
        }.build()
        return _Raven!!
    }

@Suppress("ObjectPropertyName")
private var _Raven: ImageVector? = null
