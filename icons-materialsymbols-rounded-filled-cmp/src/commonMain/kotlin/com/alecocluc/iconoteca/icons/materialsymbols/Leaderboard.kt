package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Leaderboard: ImageVector
    get() {
        if (_Leaderboard != null) {
            return _Leaderboard!!
        }
        _Leaderboard = ImageVector.Builder(
            name = "Leaderboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 840f)
                quadTo(97.25f, 840f, 88.63f, 831.37f)
                quadTo(80f, 822.75f, 80f, 810f)
                lineTo(80f, 390f)
                quadTo(80f, 377.25f, 88.63f, 368.62f)
                quadTo(97.25f, 360f, 110f, 360f)
                lineTo(260f, 360f)
                quadTo(272.75f, 360f, 281.38f, 368.62f)
                quadTo(290f, 377.25f, 290f, 390f)
                lineTo(290f, 810f)
                quadTo(290f, 822.75f, 281.38f, 831.37f)
                quadTo(272.75f, 840f, 260f, 840f)
                lineTo(110f, 840f)
                close()
                moveTo(405f, 840f)
                quadTo(392.25f, 840f, 383.63f, 831.37f)
                quadTo(375f, 822.75f, 375f, 810f)
                lineTo(375f, 150f)
                quadTo(375f, 137.25f, 383.63f, 128.62f)
                quadTo(392.25f, 120f, 405f, 120f)
                lineTo(555f, 120f)
                quadTo(567.75f, 120f, 576.38f, 128.62f)
                quadTo(585f, 137.25f, 585f, 150f)
                lineTo(585f, 810f)
                quadTo(585f, 822.75f, 576.38f, 831.37f)
                quadTo(567.75f, 840f, 555f, 840f)
                lineTo(405f, 840f)
                close()
                moveTo(700f, 840f)
                quadTo(687.25f, 840f, 678.63f, 831.37f)
                quadTo(670f, 822.75f, 670f, 810f)
                lineTo(670f, 470f)
                quadTo(670f, 457.25f, 678.63f, 448.62f)
                quadTo(687.25f, 440f, 700f, 440f)
                lineTo(850f, 440f)
                quadTo(862.75f, 440f, 871.38f, 448.62f)
                quadTo(880f, 457.25f, 880f, 470f)
                lineTo(880f, 810f)
                quadTo(880f, 822.75f, 871.38f, 831.37f)
                quadTo(862.75f, 840f, 850f, 840f)
                lineTo(700f, 840f)
                close()
            }
        }.build()
        return _Leaderboard!!
    }

@Suppress("ObjectPropertyName")
private var _Leaderboard: ImageVector? = null
