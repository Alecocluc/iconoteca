package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Transform: ImageVector
    get() {
        if (_Transform != null) {
            return _Transform!!
        }
        _Transform = ImageVector.Builder(
            name = "Transform",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 353f)
                lineTo(110f, 353f)
                quadTo(97.25f, 353f, 88.63f, 344.32f)
                quadTo(80f, 335.65f, 80f, 322.82f)
                quadTo(80f, 310f, 88.63f, 301.5f)
                quadTo(97.25f, 293f, 110f, 293f)
                lineTo(290f, 293f)
                lineTo(290f, 154f)
                lineTo(231f, 213f)
                quadTo(222f, 222f, 210f, 222f)
                quadTo(198f, 222f, 188.61f, 213f)
                quadTo(180f, 204f, 180f, 192f)
                quadTo(180f, 180f, 189f, 171f)
                lineTo(299f, 61f)
                quadTo(308f, 52f, 320f, 52f)
                quadTo(332f, 52f, 341f, 61f)
                lineTo(451f, 171f)
                quadTo(460f, 180f, 460f, 192f)
                quadTo(460f, 204f, 451.39f, 213f)
                quadTo(442f, 222f, 430f, 222f)
                quadTo(418f, 222f, 409f, 213f)
                lineTo(350f, 154f)
                lineTo(350f, 607f)
                lineTo(850f, 607f)
                quadTo(862.75f, 607f, 871.38f, 615.68f)
                quadTo(880f, 624.35f, 880f, 637.18f)
                quadTo(880f, 650f, 871.38f, 658.5f)
                quadTo(862.75f, 667f, 850f, 667f)
                lineTo(670f, 667f)
                lineTo(670f, 806f)
                lineTo(729f, 747f)
                quadTo(738f, 738f, 750f, 738f)
                quadTo(762f, 738f, 771.39f, 747f)
                quadTo(780f, 756f, 780f, 768f)
                quadTo(780f, 780f, 771f, 789f)
                lineTo(661f, 899f)
                quadTo(652f, 908f, 640f, 908f)
                quadTo(628f, 908f, 619f, 899f)
                lineTo(509f, 789f)
                quadTo(500f, 780f, 500f, 768f)
                quadTo(500f, 756f, 508.61f, 747f)
                quadTo(518f, 738f, 530f, 738f)
                quadTo(542f, 738f, 551f, 747f)
                lineTo(610f, 806f)
                lineTo(610f, 667f)
                lineTo(350f, 667f)
                quadTo(324f, 667f, 307f, 650f)
                quadTo(290f, 633f, 290f, 607f)
                lineTo(290f, 353f)
                close()
                moveTo(610f, 547f)
                lineTo(610f, 353f)
                lineTo(410f, 353f)
                lineTo(410f, 293f)
                lineTo(610f, 293f)
                quadTo(636f, 293f, 653f, 310f)
                quadTo(670f, 327f, 670f, 353f)
                lineTo(670f, 547f)
                lineTo(610f, 547f)
                close()
            }
        }.build()
        return _Transform!!
    }

@Suppress("ObjectPropertyName")
private var _Transform: ImageVector? = null
