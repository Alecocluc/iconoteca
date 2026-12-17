package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.5f, 339.5f)
                quadTo(200f, 318f, 200f, 288f)
                quadTo(200f, 258f, 221.5f, 236.5f)
                quadTo(243f, 215f, 273f, 215f)
                quadTo(303f, 215f, 324.5f, 236.5f)
                quadTo(346f, 258f, 346f, 288f)
                quadTo(346f, 318f, 324.5f, 339.5f)
                quadTo(303f, 361f, 273f, 361f)
                quadTo(243f, 361f, 221.5f, 339.5f)
                close()
                moveTo(186f, 880f)
                quadTo(168f, 880f, 154f, 868.5f)
                quadTo(140f, 857f, 140f, 840f)
                quadTo(115f, 840f, 97.5f, 822.5f)
                quadTo(80f, 805f, 80f, 780f)
                lineTo(80f, 550f)
                quadTo(80f, 537f, 88.5f, 528.5f)
                quadTo(97f, 520f, 110f, 520f)
                lineTo(200f, 520f)
                lineTo(200f, 492f)
                quadTo(200f, 457f, 225f, 432f)
                quadTo(250f, 407f, 285f, 407f)
                quadTo(304f, 407f, 321f, 414f)
                quadTo(338f, 421f, 351f, 435f)
                lineTo(403f, 494f)
                quadTo(410f, 502f, 417.5f, 508.5f)
                quadTo(425f, 515f, 433f, 520f)
                lineTo(740f, 520f)
                lineTo(740f, 186f)
                quadTo(740f, 167f, 727.5f, 153.5f)
                quadTo(715f, 140f, 696f, 140f)
                quadTo(686f, 140f, 677f, 142f)
                quadTo(668f, 144f, 661f, 151f)
                lineTo(609f, 203f)
                quadTo(614f, 220f, 610.5f, 237.5f)
                quadTo(607f, 255f, 598f, 271f)
                lineTo(496f, 174f)
                quadTo(512f, 163f, 531f, 160f)
                quadTo(550f, 157f, 568f, 164f)
                lineTo(620f, 113f)
                quadTo(635f, 98f, 654.5f, 89f)
                quadTo(674f, 80f, 696f, 80f)
                quadTo(740f, 80f, 770f, 111f)
                quadTo(800f, 142f, 800f, 186f)
                lineTo(800f, 520f)
                lineTo(850f, 520f)
                quadTo(863f, 520f, 871.5f, 528.5f)
                quadTo(880f, 537f, 880f, 550f)
                lineTo(880f, 780f)
                quadTo(880f, 805f, 862.5f, 822.5f)
                quadTo(845f, 840f, 820f, 840f)
                quadTo(820f, 857f, 806f, 868.5f)
                quadTo(792f, 880f, 773f, 880f)
                lineTo(186f, 880f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
