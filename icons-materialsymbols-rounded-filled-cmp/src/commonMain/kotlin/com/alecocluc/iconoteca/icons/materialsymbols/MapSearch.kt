package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MapSearch: ImageVector
    get() {
        if (_MapSearch != null) {
            return _MapSearch!!
        }
        _MapSearch = ImageVector.Builder(
            name = "MapSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(718f, 722f)
                quadTo(744f, 696f, 744f, 658f)
                quadTo(744f, 620f, 718f, 594f)
                quadTo(692f, 568f, 654f, 568f)
                quadTo(616f, 568f, 590f, 594f)
                quadTo(564f, 620f, 564f, 658f)
                quadTo(564f, 696f, 590f, 722f)
                quadTo(616f, 748f, 654f, 748f)
                quadTo(692f, 748f, 718f, 722f)
                close()
                moveTo(654f, 808f)
                quadTo(592f, 808f, 548f, 764f)
                quadTo(504f, 720f, 504f, 658f)
                quadTo(504f, 595f, 548f, 551.5f)
                quadTo(592f, 508f, 654f, 508f)
                quadTo(717f, 508f, 760.5f, 551.5f)
                quadTo(804f, 595f, 804f, 658f)
                quadTo(804f, 681f, 797.5f, 702f)
                quadTo(791f, 723f, 779f, 741f)
                lineTo(861f, 823f)
                quadTo(869f, 831f, 869f, 842f)
                quadTo(869f, 853f, 861f, 861f)
                quadTo(853f, 869f, 842f, 869f)
                quadTo(831f, 869f, 823f, 861f)
                lineTo(741f, 780f)
                quadTo(722f, 794f, 700.5f, 801f)
                quadTo(679f, 808f, 654f, 808f)
                close()
                moveTo(170f, 818f)
                quadTo(153f, 827f, 136.5f, 817f)
                quadTo(120f, 807f, 120f, 787f)
                lineTo(120f, 229f)
                quadTo(120f, 216f, 127.5f, 206f)
                quadTo(135f, 196f, 147f, 191f)
                lineTo(329f, 127f)
                quadTo(339f, 123f, 349f, 123.5f)
                quadTo(359f, 124f, 369f, 127f)
                lineTo(612f, 212f)
                lineTo(790f, 141f)
                quadTo(807f, 133f, 823.5f, 142.5f)
                quadTo(840f, 152f, 840f, 172f)
                lineTo(840f, 507f)
                quadTo(840f, 518f, 828.5f, 522.5f)
                quadTo(817f, 527f, 809f, 517f)
                quadTo(779f, 484f, 739f, 466f)
                quadTo(699f, 448f, 654f, 448f)
                quadTo(643f, 448f, 633.5f, 449f)
                quadTo(624f, 450f, 613f, 452f)
                quadTo(599f, 455f, 588.5f, 447f)
                quadTo(578f, 439f, 578f, 426f)
                lineTo(578f, 260f)
                lineTo(382f, 194f)
                lineTo(382f, 703f)
                quadTo(382f, 717f, 374.5f, 728.5f)
                quadTo(367f, 740f, 354f, 745f)
                lineTo(170f, 818f)
                close()
            }
        }.build()
        return _MapSearch!!
    }

@Suppress("ObjectPropertyName")
private var _MapSearch: ImageVector? = null
