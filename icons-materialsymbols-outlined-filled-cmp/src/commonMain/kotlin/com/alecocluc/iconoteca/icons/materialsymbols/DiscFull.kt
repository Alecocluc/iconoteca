package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DiscFull: ImageVector
    get() {
        if (_DiscFull != null) {
            return _DiscFull!!
        }
        _DiscFull = ImageVector.Builder(
            name = "DiscFull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(477f, 880f)
                quadTo(394f, 880f, 321f, 848.5f)
                quadTo(248f, 817f, 194f, 763f)
                quadTo(140f, 709f, 108.5f, 636f)
                quadTo(77f, 563f, 77f, 480f)
                quadTo(77f, 397f, 108.5f, 324f)
                quadTo(140f, 251f, 194f, 197f)
                quadTo(248f, 143f, 321f, 111.5f)
                quadTo(394f, 80f, 477f, 80f)
                quadTo(605f, 80f, 708.5f, 153f)
                quadTo(812f, 226f, 857f, 346f)
                lineTo(756f, 346f)
                lineTo(756f, 767f)
                quadTo(699f, 821f, 627f, 850.5f)
                quadTo(555f, 880f, 477f, 880f)
                close()
                moveTo(597.5f, 600.38f)
                quadTo(647f, 550.76f, 647f, 479.88f)
                quadTo(647f, 409f, 597.38f, 359.5f)
                quadTo(547.76f, 310f, 476.88f, 310f)
                quadTo(406f, 310f, 356.5f, 359.62f)
                quadTo(307f, 409.24f, 307f, 480.12f)
                quadTo(307f, 551f, 356.62f, 600.5f)
                quadTo(406.24f, 650f, 477.12f, 650f)
                quadTo(548f, 650f, 597.5f, 600.38f)
                close()
                moveTo(448.5f, 508.5f)
                quadTo(437f, 497f, 437f, 480f)
                quadTo(437f, 463f, 448.5f, 451.5f)
                quadTo(460f, 440f, 477f, 440f)
                quadTo(494f, 440f, 505.5f, 451.5f)
                quadTo(517f, 463f, 517f, 480f)
                quadTo(517f, 497f, 505.5f, 508.5f)
                quadTo(494f, 520f, 477f, 520f)
                quadTo(460f, 520f, 448.5f, 508.5f)
                close()
                moveTo(826.5f, 863.52f)
                quadTo(817f, 854.04f, 817f, 840.02f)
                quadTo(817f, 826f, 826.48f, 816.5f)
                quadTo(835.96f, 807f, 849.98f, 807f)
                quadTo(864f, 807f, 873.5f, 816.48f)
                quadTo(883f, 825.96f, 883f, 839.98f)
                quadTo(883f, 854f, 873.52f, 863.5f)
                quadTo(864.04f, 873f, 850.02f, 873f)
                quadTo(836f, 873f, 826.5f, 863.52f)
                close()
                moveTo(817f, 733f)
                lineTo(817f, 406f)
                lineTo(877f, 406f)
                lineTo(877f, 733f)
                lineTo(817f, 733f)
                close()
            }
        }.build()
        return _DiscFull!!
    }

@Suppress("ObjectPropertyName")
private var _DiscFull: ImageVector? = null
