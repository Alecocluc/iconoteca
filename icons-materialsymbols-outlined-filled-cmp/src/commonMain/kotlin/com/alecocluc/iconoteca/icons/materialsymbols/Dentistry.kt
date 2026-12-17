package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Dentistry: ImageVector
    get() {
        if (_Dentistry != null) {
            return _Dentistry!!
        }
        _Dentistry = ImageVector.Builder(
            name = "Dentistry",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 85f)
                quadTo(746f, 85f, 793f, 132f)
                quadTo(840f, 179f, 840f, 245f)
                quadTo(840f, 256f, 838.5f, 274.5f)
                quadTo(837f, 293f, 834f, 317f)
                lineTo(779f, 720f)
                quadTo(774f, 761f, 743f, 783.5f)
                quadTo(712f, 806f, 677f, 806f)
                quadTo(656f, 806f, 636f, 797f)
                quadTo(616f, 788f, 602f, 768f)
                lineTo(495f, 612f)
                quadTo(493f, 609f, 488.5f, 607f)
                quadTo(484f, 605f, 479f, 605f)
                quadTo(477f, 605f, 463f, 614f)
                lineTo(359f, 765f)
                quadTo(345f, 786f, 324f, 796f)
                quadTo(303f, 806f, 281f, 806f)
                quadTo(246f, 806f, 215.5f, 783.5f)
                quadTo(185f, 761f, 180f, 719f)
                lineTo(126f, 317f)
                quadTo(123f, 293f, 121.5f, 274.5f)
                quadTo(120f, 256f, 120f, 245f)
                quadTo(120f, 179f, 167f, 132f)
                quadTo(214f, 85f, 280f, 85f)
                quadTo(316f, 85f, 337.5f, 94.5f)
                quadTo(359f, 104f, 379f, 115f)
                quadTo(399f, 126f, 421.5f, 135.5f)
                quadTo(444f, 145f, 480f, 145f)
                quadTo(516f, 145f, 538.5f, 135.5f)
                quadTo(561f, 126f, 581f, 115f)
                quadTo(601f, 104f, 623f, 94.5f)
                quadTo(645f, 85f, 680f, 85f)
                close()
            }
        }.build()
        return _Dentistry!!
    }

@Suppress("ObjectPropertyName")
private var _Dentistry: ImageVector? = null
