package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MapPinHeart: ImageVector
    get() {
        if (_MapPinHeart != null) {
            return _MapPinHeart!!
        }
        _MapPinHeart = ImageVector.Builder(
            name = "MapPinHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(480f, 572f)
                quadTo(534f, 522f, 564f, 492f)
                quadTo(594f, 462f, 611f, 442f)
                quadTo(627f, 422f, 633.5f, 405f)
                quadTo(640f, 388f, 640f, 368f)
                quadTo(640f, 332f, 614f, 306f)
                quadTo(588f, 280f, 552f, 280f)
                quadTo(531f, 280f, 511.5f, 288.5f)
                quadTo(492f, 297f, 480f, 312f)
                quadTo(468f, 297f, 449f, 288.5f)
                quadTo(430f, 280f, 408f, 280f)
                quadTo(372f, 280f, 346f, 306f)
                quadTo(320f, 332f, 320f, 368f)
                quadTo(320f, 389f, 326f, 405f)
                quadTo(332f, 421f, 348f, 441f)
                quadTo(365f, 461f, 394f, 491f)
                quadTo(423f, 521f, 480f, 572f)
                close()
            }
        }.build()
        return _MapPinHeart!!
    }

@Suppress("ObjectPropertyName")
private var _MapPinHeart: ImageVector? = null
