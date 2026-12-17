package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FmdBad: ImageVector
    get() {
        if (_FmdBad != null) {
            return _FmdBad!!
        }
        _FmdBad = ImageVector.Builder(
            name = "FmdBad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501.5f, 431.5f)
                quadTo(510f, 423f, 510f, 410f)
                lineTo(510f, 270f)
                quadTo(510f, 257f, 501.5f, 248.5f)
                quadTo(493f, 240f, 480f, 240f)
                quadTo(467f, 240f, 458.5f, 248.5f)
                quadTo(450f, 257f, 450f, 270f)
                lineTo(450f, 410f)
                quadTo(450f, 423f, 458.5f, 431.5f)
                quadTo(467f, 440f, 480f, 440f)
                quadTo(493f, 440f, 501.5f, 431.5f)
                close()
                moveTo(480f, 580f)
                quadTo(492f, 580f, 501f, 571f)
                quadTo(510f, 562f, 510f, 550f)
                quadTo(510f, 538f, 501f, 529f)
                quadTo(492f, 520f, 480f, 520f)
                quadTo(468f, 520f, 459f, 529f)
                quadTo(450f, 538f, 450f, 550f)
                quadTo(450f, 562f, 459f, 571f)
                quadTo(468f, 580f, 480f, 580f)
                close()
                moveTo(480f, 801f)
                quadTo(613f, 680f, 676.5f, 581.5f)
                quadTo(740f, 483f, 740f, 408f)
                quadTo(740f, 290f, 664.5f, 215f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215f)
                quadTo(220f, 290f, 220f, 408f)
                quadTo(220f, 483f, 285f, 581.5f)
                quadTo(350f, 680f, 480f, 801f)
                close()
                moveTo(458.5f, 856.5f)
                quadTo(448f, 853f, 440f, 845f)
                quadTo(398f, 807f, 349f, 757.5f)
                quadTo(300f, 708f, 258f, 651f)
                quadTo(216f, 594f, 188f, 532f)
                quadTo(160f, 470f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 470f, 772f, 532f)
                quadTo(744f, 594f, 702f, 651f)
                quadTo(660f, 708f, 611f, 757.5f)
                quadTo(562f, 807f, 520f, 845f)
                quadTo(512f, 853f, 501.5f, 856.5f)
                quadTo(491f, 860f, 480f, 860f)
                quadTo(469f, 860f, 458.5f, 856.5f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _FmdBad!!
    }

@Suppress("ObjectPropertyName")
private var _FmdBad: ImageVector? = null
