package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SaveAs: ImageVector
    get() {
        if (_SaveAs != null) {
            return _SaveAs!!
        }
        _SaveAs = ImageVector.Builder(
            name = "SaveAs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 920f)
                lineTo(520f, 797f)
                lineTo(741f, 577f)
                quadTo(750f, 568f, 761f, 564f)
                quadTo(772f, 560f, 783f, 560f)
                quadTo(795f, 560f, 806f, 564.5f)
                quadTo(817f, 569f, 826f, 578f)
                lineTo(863f, 615f)
                quadTo(872f, 624f, 876f, 635f)
                quadTo(880f, 646f, 880f, 657f)
                quadTo(880f, 668f, 875.5f, 679.5f)
                quadTo(871f, 691f, 862f, 700f)
                lineTo(643f, 920f)
                lineTo(520f, 920f)
                close()
                moveTo(233f, 376f)
                lineTo(591f, 376f)
                lineTo(591f, 233f)
                lineTo(233f, 233f)
                lineTo(233f, 376f)
                close()
                moveTo(783f, 696f)
                lineTo(820f, 657f)
                lineTo(783f, 620f)
                lineTo(745f, 658f)
                lineTo(783f, 696f)
                close()
                moveTo(460f, 840f)
                lineTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(683f, 120f)
                lineTo(840f, 277f)
                lineTo(840f, 515f)
                quadTo(826f, 507f, 811f, 503.5f)
                quadTo(796f, 500f, 780f, 500f)
                quadTo(758f, 501f, 737f, 509f)
                quadTo(716f, 517f, 699f, 534f)
                lineTo(571f, 662f)
                quadTo(577f, 651f, 580.5f, 638f)
                quadTo(584f, 625f, 584f, 611f)
                quadTo(584f, 568f, 553.5f, 537.5f)
                quadTo(523f, 507f, 480f, 507f)
                quadTo(437f, 507f, 406.5f, 537.5f)
                quadTo(376f, 568f, 376f, 611f)
                quadTo(376f, 654f, 406.5f, 684.5f)
                quadTo(437f, 715f, 480f, 715f)
                quadTo(494f, 715f, 506.5f, 711.5f)
                quadTo(519f, 708f, 530f, 702f)
                lineTo(460f, 772f)
                lineTo(460f, 840f)
                close()
            }
        }.build()
        return _SaveAs!!
    }

@Suppress("ObjectPropertyName")
private var _SaveAs: ImageVector? = null
