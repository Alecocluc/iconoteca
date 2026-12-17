package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Rowing: ImageVector
    get() {
        if (_Rowing != null) {
            return _Rowing!!
        }
        _Rowing = ImageVector.Builder(
            name = "Rowing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(734f, 960f)
                lineTo(622f, 848f)
                lineTo(622f, 786f)
                lineTo(301f, 465f)
                quadTo(295f, 467f, 288.5f, 468f)
                quadTo(282f, 469f, 277f, 469f)
                lineTo(277f, 416f)
                quadTo(326f, 414f, 388f, 387f)
                quadTo(450f, 360f, 481f, 326f)
                lineTo(539f, 263f)
                quadTo(551f, 250f, 566.5f, 242f)
                quadTo(582f, 234f, 599f, 234f)
                quadTo(631f, 234f, 654f, 257f)
                quadTo(677f, 280f, 677f, 312f)
                lineTo(677f, 560f)
                quadTo(677f, 590f, 663.5f, 621f)
                quadTo(650f, 652f, 630f, 663f)
                lineTo(516f, 549f)
                lineTo(516f, 375f)
                quadTo(486f, 401f, 449f, 421f)
                quadTo(412f, 441f, 379f, 453f)
                lineTo(667f, 741f)
                lineTo(729f, 741f)
                lineTo(841f, 853f)
                lineTo(734f, 960f)
                close()
                moveTo(205f, 816f)
                lineTo(160f, 771f)
                lineTo(366f, 567f)
                lineTo(471f, 672f)
                lineTo(350f, 672f)
                lineTo(205f, 816f)
                close()
                moveTo(552.5f, 164.5f)
                quadTo(531f, 143f, 531f, 113f)
                quadTo(531f, 83f, 552.5f, 61.5f)
                quadTo(574f, 40f, 604f, 40f)
                quadTo(634f, 40f, 655.5f, 61.5f)
                quadTo(677f, 83f, 677f, 113f)
                quadTo(677f, 143f, 655.5f, 164.5f)
                quadTo(634f, 186f, 604f, 186f)
                quadTo(574f, 186f, 552.5f, 164.5f)
                close()
            }
        }.build()
        return _Rowing!!
    }

@Suppress("ObjectPropertyName")
private var _Rowing: ImageVector? = null
