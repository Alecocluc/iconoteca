package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Sports: ImageVector
    get() {
        if (_Sports != null) {
            return _Sports!!
        }
        _Sports = ImageVector.Builder(
            name = "Sports",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 760f)
                quadTo(339f, 760f, 269.5f, 690.5f)
                quadTo(200f, 621f, 200f, 520f)
                quadTo(200f, 509f, 201f, 497f)
                quadTo(202f, 485f, 204f, 476f)
                quadTo(199f, 478f, 192f, 479f)
                quadTo(185f, 480f, 180f, 480f)
                quadTo(136f, 480f, 108f, 452f)
                quadTo(80f, 424f, 80f, 380f)
                quadTo(80f, 336f, 108f, 308f)
                quadTo(136f, 280f, 180f, 280f)
                quadTo(211f, 280f, 237f, 298.5f)
                quadTo(263f, 317f, 274f, 345f)
                quadTo(305f, 317f, 348.5f, 298.5f)
                quadTo(392f, 280f, 441f, 280f)
                lineTo(850f, 280f)
                quadTo(863f, 280f, 871.5f, 288.5f)
                quadTo(880f, 297f, 880f, 310f)
                lineTo(880f, 370f)
                quadTo(880f, 383f, 871.5f, 391.5f)
                quadTo(863f, 400f, 850f, 400f)
                lineTo(680f, 400f)
                lineTo(680f, 520f)
                quadTo(680f, 621f, 610.5f, 690.5f)
                quadTo(541f, 760f, 440f, 760f)
                close()
                moveTo(209f, 409f)
                quadTo(220f, 398f, 220f, 380f)
                quadTo(220f, 362f, 209f, 351f)
                quadTo(198f, 340f, 180f, 340f)
                quadTo(162f, 340f, 151f, 351f)
                quadTo(140f, 362f, 140f, 380f)
                quadTo(140f, 398f, 151f, 409f)
                quadTo(162f, 420f, 180f, 420f)
                quadTo(198f, 420f, 209f, 409f)
                close()
                moveTo(540f, 620f)
                quadTo(580f, 580f, 580f, 520f)
                quadTo(580f, 460f, 540f, 420f)
                quadTo(500f, 380f, 440f, 380f)
                quadTo(380f, 380f, 340f, 420f)
                quadTo(300f, 460f, 300f, 520f)
                quadTo(300f, 580f, 340f, 620f)
                quadTo(380f, 660f, 440f, 660f)
                quadTo(500f, 660f, 540f, 620f)
                close()
                moveTo(496.5f, 576.5f)
                quadTo(520f, 553f, 520f, 520f)
                quadTo(520f, 487f, 496.5f, 463.5f)
                quadTo(473f, 440f, 440f, 440f)
                quadTo(407f, 440f, 383.5f, 463.5f)
                quadTo(360f, 487f, 360f, 520f)
                quadTo(360f, 553f, 383.5f, 576.5f)
                quadTo(407f, 600f, 440f, 600f)
                quadTo(473f, 600f, 496.5f, 576.5f)
                close()
                moveTo(440f, 520f)
                close()
            }
        }.build()
        return _Sports!!
    }

@Suppress("ObjectPropertyName")
private var _Sports: ImageVector? = null
