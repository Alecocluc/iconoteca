package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RemoveDone: ImageVector
    get() {
        if (_RemoveDone != null) {
            return _RemoveDone!!
        }
        _RemoveDone = ImageVector.Builder(
            name = "RemoveDone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(835f, 850f)
                lineTo(581f, 596f)
                lineTo(488f, 689f)
                quadTo(479f, 698f, 467f, 698f)
                quadTo(455f, 698f, 446f, 689f)
                lineTo(264f, 507f)
                quadTo(255f, 498f, 255.5f, 485.5f)
                quadTo(256f, 473f, 265f, 464f)
                quadTo(274f, 455f, 286.5f, 455f)
                quadTo(299f, 455f, 308f, 464f)
                lineTo(467f, 624f)
                lineTo(538f, 553f)
                lineTo(129f, 145f)
                quadTo(120f, 136f, 120.5f, 123.5f)
                quadTo(121f, 111f, 130f, 102f)
                quadTo(139f, 93f, 151.5f, 93f)
                quadTo(164f, 93f, 173f, 102f)
                lineTo(878f, 808f)
                quadTo(887f, 817f, 887f, 829f)
                quadTo(887f, 841f, 878f, 850f)
                quadTo(869f, 859f, 856.5f, 859f)
                quadTo(844f, 859f, 835f, 850f)
                close()
                moveTo(276f, 689f)
                lineTo(94f, 507f)
                quadTo(85f, 498f, 85.5f, 485.5f)
                quadTo(86f, 473f, 95f, 464f)
                quadTo(104f, 455f, 116.5f, 455f)
                quadTo(129f, 455f, 138f, 464f)
                lineTo(297f, 624f)
                lineTo(340f, 667f)
                lineTo(318f, 689f)
                quadTo(309f, 698f, 297f, 698f)
                quadTo(285f, 698f, 276f, 689f)
                close()
                moveTo(666f, 511f)
                lineTo(623f, 468f)
                lineTo(830f, 261f)
                quadTo(839f, 252f, 851.5f, 252f)
                quadTo(864f, 252f, 873f, 261f)
                quadTo(882f, 270f, 882f, 282.5f)
                quadTo(882f, 295f, 873f, 304f)
                lineTo(666f, 511f)
                close()
                moveTo(581f, 426f)
                lineTo(538f, 383f)
                lineTo(660f, 261f)
                quadTo(669f, 252f, 681.5f, 252f)
                quadTo(694f, 252f, 703f, 261f)
                quadTo(712f, 270f, 712f, 282.5f)
                quadTo(712f, 295f, 703f, 304f)
                lineTo(581f, 426f)
                close()
            }
        }.build()
        return _RemoveDone!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveDone: ImageVector? = null
