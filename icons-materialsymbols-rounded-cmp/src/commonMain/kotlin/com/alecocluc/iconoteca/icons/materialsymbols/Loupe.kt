package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Loupe: ImageVector
    get() {
        if (_Loupe != null) {
            return _Loupe!!
        }
        _Loupe = ImageVector.Builder(
            name = "Loupe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 514f)
                lineTo(450f, 652f)
                quadTo(450f, 664.75f, 458.68f, 673.37f)
                quadTo(467.35f, 682f, 480.18f, 682f)
                quadTo(493f, 682f, 501.5f, 673.37f)
                quadTo(510f, 664.75f, 510f, 652f)
                lineTo(510f, 514f)
                lineTo(648f, 514f)
                quadTo(660.75f, 514f, 669.38f, 505.32f)
                quadTo(678f, 496.65f, 678f, 483.82f)
                quadTo(678f, 471f, 669.38f, 462.5f)
                quadTo(660.75f, 454f, 648f, 454f)
                lineTo(510f, 454f)
                lineTo(510f, 316f)
                quadTo(510f, 303.25f, 501.32f, 294.62f)
                quadTo(492.65f, 286f, 479.82f, 286f)
                quadTo(467f, 286f, 458.5f, 294.62f)
                quadTo(450f, 303.25f, 450f, 316f)
                lineTo(450f, 454f)
                lineTo(312f, 454f)
                quadTo(299.25f, 454f, 290.63f, 462.68f)
                quadTo(282f, 471.35f, 282f, 484.18f)
                quadTo(282f, 497f, 290.63f, 505.5f)
                quadTo(299.25f, 514f, 312f, 514f)
                lineTo(450f, 514f)
                close()
                moveTo(479.59f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                lineTo(880f, 798f)
                quadTo(880f, 831.82f, 855.91f, 855.91f)
                quadTo(831.83f, 880f, 798f, 880f)
                lineTo(479.59f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622.38f, 820f, 721.19f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                quadTo(820f, 337.62f, 721.19f, 238.81f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(337.63f, 140f, 238.81f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 622.37f, 238.81f, 721.19f)
                quadTo(337.63f, 820f, 480f, 820f)
                close()
                moveTo(480f, 484f)
                close()
            }
        }.build()
        return _Loupe!!
    }

@Suppress("ObjectPropertyName")
private var _Loupe: ImageVector? = null
