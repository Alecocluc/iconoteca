package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Outbound: ImageVector
    get() {
        if (_Outbound != null) {
            return _Outbound!!
        }
        _Outbound = ImageVector.Builder(
            name = "Outbound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 422f)
                lineTo(580f, 516f)
                quadTo(580f, 528.75f, 588.68f, 537.37f)
                quadTo(597.35f, 546f, 610.18f, 546f)
                quadTo(623f, 546f, 631.5f, 537.37f)
                quadTo(640f, 528.75f, 640f, 516f)
                lineTo(640f, 350f)
                quadTo(640f, 337.25f, 631.38f, 328.62f)
                quadTo(622.75f, 320f, 610f, 320f)
                lineTo(444f, 320f)
                quadTo(431.25f, 320f, 422.63f, 328.68f)
                quadTo(414f, 337.35f, 414f, 350.18f)
                quadTo(414f, 363f, 422.63f, 371.5f)
                quadTo(431.25f, 380f, 444f, 380f)
                lineTo(537f, 380f)
                lineTo(325f, 592f)
                quadTo(316f, 601f, 316f, 613.16f)
                quadTo(316f, 625.32f, 324.61f, 634.16f)
                quadTo(334f, 643f, 346.47f, 643f)
                quadTo(358.93f, 643f, 368f, 634f)
                lineTo(580f, 422f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480.5f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 479.5f)
                quadTo(820f, 338f, 721.19f, 239f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480.5f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Outbound!!
    }

@Suppress("ObjectPropertyName")
private var _Outbound: ImageVector? = null
