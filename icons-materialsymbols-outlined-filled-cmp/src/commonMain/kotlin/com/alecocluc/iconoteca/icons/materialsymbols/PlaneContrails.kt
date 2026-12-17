package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaneContrails: ImageVector
    get() {
        if (_PlaneContrails != null) {
            return _PlaneContrails!!
        }
        _PlaneContrails = ImageVector.Builder(
            name = "PlaneContrails",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(371f, 880f)
                lineTo(329f, 837f)
                lineTo(502f, 664f)
                lineTo(545f, 706f)
                lineTo(371f, 880f)
                close()
                moveTo(578f, 880f)
                lineTo(535f, 838f)
                lineTo(689f, 684f)
                lineTo(731f, 727f)
                lineTo(578f, 880f)
                close()
                moveTo(123f, 426f)
                lineTo(80f, 383f)
                lineTo(233f, 230f)
                lineTo(276f, 273f)
                lineTo(123f, 426f)
                close()
                moveTo(123f, 632f)
                lineTo(80f, 590f)
                lineTo(254f, 416f)
                lineTo(297f, 458f)
                lineTo(123f, 632f)
                close()
                moveTo(771f, 606f)
                lineTo(672f, 359f)
                lineTo(575f, 457f)
                lineTo(595f, 554f)
                lineTo(561f, 588f)
                lineTo(493f, 467f)
                lineTo(372f, 399f)
                lineTo(406f, 365f)
                lineTo(504f, 385f)
                lineTo(601f, 288f)
                lineTo(354f, 189f)
                lineTo(399f, 147f)
                lineTo(696f, 194f)
                lineTo(794f, 95f)
                quadTo(801f, 88f, 810f, 84.5f)
                quadTo(819f, 81f, 829f, 81f)
                quadTo(839f, 81f, 848f, 84.5f)
                quadTo(857f, 88f, 865f, 96f)
                quadTo(873f, 103f, 876.5f, 112f)
                quadTo(880f, 121f, 880f, 130f)
                quadTo(880f, 140f, 876f, 149f)
                quadTo(872f, 158f, 864f, 166f)
                lineTo(766f, 264f)
                lineTo(813f, 561f)
                lineTo(771f, 606f)
                close()
            }
        }.build()
        return _PlaneContrails!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneContrails: ImageVector? = null
