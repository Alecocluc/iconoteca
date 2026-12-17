package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Leaderboard: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 360f)
                lineTo(327f, 360f)
                lineTo(327f, 120f)
                lineTo(633f, 120f)
                lineTo(633f, 440f)
                lineTo(880f, 440f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _Leaderboard!!
    }

@Suppress("ObjectPropertyName")
private var _Leaderboard: ImageVector? = null
