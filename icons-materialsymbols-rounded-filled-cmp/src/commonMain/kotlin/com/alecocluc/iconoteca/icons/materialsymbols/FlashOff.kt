package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlashOff: ImageVector
    get() {
        if (_FlashOff != null) {
            return _FlashOff!!
        }
        _FlashOff = ImageVector.Builder(
            name = "FlashOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(606f, 520f)
                lineTo(299f, 213f)
                quadTo(287f, 201f, 281.5f, 186.5f)
                quadTo(276f, 172f, 276f, 157f)
                quadTo(276f, 128f, 295.5f, 104f)
                quadTo(315f, 80f, 350f, 80f)
                lineTo(618f, 80f)
                quadTo(642f, 80f, 656.5f, 98.5f)
                quadTo(671f, 117f, 664f, 140f)
                lineTo(600f, 360f)
                lineTo(674f, 360f)
                quadTo(701f, 360f, 714f, 384f)
                quadTo(727f, 408f, 711f, 431f)
                lineTo(652f, 516f)
                quadTo(644f, 527f, 630f, 528.5f)
                quadTo(616f, 530f, 606f, 520f)
                close()
                moveTo(792f, 877f)
                lineTo(561f, 647f)
                lineTo(441f, 821f)
                quadTo(437f, 827f, 430f, 829f)
                quadTo(423f, 831f, 416f, 829f)
                quadTo(409f, 827f, 404.5f, 821.5f)
                quadTo(400f, 816f, 400f, 808f)
                lineTo(400f, 560f)
                lineTo(340f, 560f)
                quadTo(315f, 560f, 297.5f, 542.5f)
                quadTo(280f, 525f, 280f, 500f)
                lineTo(280f, 366f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73.5f, 146.5f)
                quadTo(74f, 134f, 83f, 125f)
                quadTo(92f, 116f, 104.5f, 116f)
                quadTo(117f, 116f, 126f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
            }
        }.build()
        return _FlashOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOff: ImageVector? = null
