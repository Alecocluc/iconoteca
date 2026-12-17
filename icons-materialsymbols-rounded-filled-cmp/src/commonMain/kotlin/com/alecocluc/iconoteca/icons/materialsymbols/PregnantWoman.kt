package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PregnantWoman: ImageVector
    get() {
        if (_PregnantWoman != null) {
            return _PregnantWoman!!
        }
        _PregnantWoman = ImageVector.Builder(
            name = "PregnantWoman",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(411f, 850f)
                lineTo(411f, 700f)
                lineTo(350f, 700f)
                quadTo(337.25f, 700f, 328.63f, 691.37f)
                quadTo(320f, 682.75f, 320f, 670f)
                lineTo(320f, 386f)
                quadTo(320f, 336f, 348f, 308f)
                quadTo(376f, 280f, 425.5f, 280f)
                quadTo(475f, 280f, 501.5f, 313f)
                quadTo(528f, 346f, 528f, 386f)
                quadTo(580f, 392f, 610f, 427.5f)
                quadTo(640f, 463f, 640f, 517f)
                lineTo(640f, 670f)
                quadTo(640f, 682.75f, 631.38f, 691.37f)
                quadTo(622.75f, 700f, 610f, 700f)
                lineTo(485f, 700f)
                lineTo(485f, 850f)
                quadTo(485f, 862.75f, 476.38f, 871.37f)
                quadTo(467.75f, 880f, 455f, 880f)
                lineTo(441f, 880f)
                quadTo(428.25f, 880f, 419.63f, 871.37f)
                quadTo(411f, 862.75f, 411f, 850f)
                close()
                moveTo(374.5f, 204.58f)
                quadTo(353f, 183.16f, 353f, 153.08f)
                quadTo(353f, 123f, 374.42f, 101.5f)
                quadTo(395.84f, 80f, 425.92f, 80f)
                quadTo(456f, 80f, 477.5f, 101.42f)
                quadTo(499f, 122.84f, 499f, 152.92f)
                quadTo(499f, 183f, 477.58f, 204.5f)
                quadTo(456.16f, 226f, 426.08f, 226f)
                quadTo(396f, 226f, 374.5f, 204.58f)
                close()
            }
        }.build()
        return _PregnantWoman!!
    }

@Suppress("ObjectPropertyName")
private var _PregnantWoman: ImageVector? = null
