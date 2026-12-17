package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Leaderboard: ImageVector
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
                moveTo(140f, 780f)
                lineTo(327f, 780f)
                lineTo(327f, 420f)
                lineTo(140f, 420f)
                lineTo(140f, 780f)
                close()
                moveTo(387f, 780f)
                lineTo(573f, 780f)
                lineTo(573f, 180f)
                lineTo(387f, 180f)
                lineTo(387f, 780f)
                close()
                moveTo(633f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 500f)
                lineTo(633f, 500f)
                lineTo(633f, 780f)
                close()
                moveTo(80f, 780f)
                lineTo(80f, 420f)
                quadTo(80f, 395.25f, 97.63f, 377.62f)
                quadTo(115.25f, 360f, 140f, 360f)
                lineTo(327f, 360f)
                lineTo(327f, 180f)
                quadTo(327f, 155.25f, 344.63f, 137.62f)
                quadTo(362.25f, 120f, 387f, 120f)
                lineTo(573f, 120f)
                quadTo(597.75f, 120f, 615.38f, 137.62f)
                quadTo(633f, 155.25f, 633f, 180f)
                lineTo(633f, 440f)
                lineTo(820f, 440f)
                quadTo(844.75f, 440f, 862.38f, 457.62f)
                quadTo(880f, 475.25f, 880f, 500f)
                lineTo(880f, 780f)
                quadTo(880f, 804.75f, 862.38f, 822.37f)
                quadTo(844.75f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                quadTo(115.25f, 840f, 97.63f, 822.37f)
                quadTo(80f, 804.75f, 80f, 780f)
                close()
            }
        }.build()
        return _Leaderboard!!
    }

@Suppress("ObjectPropertyName")
private var _Leaderboard: ImageVector? = null
