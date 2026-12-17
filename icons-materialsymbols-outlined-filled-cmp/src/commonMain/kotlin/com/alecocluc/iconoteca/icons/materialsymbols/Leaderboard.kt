package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Leaderboard: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 360f)
                lineTo(290f, 360f)
                lineTo(290f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(375f, 840f)
                lineTo(375f, 120f)
                lineTo(585f, 120f)
                lineTo(585f, 840f)
                lineTo(375f, 840f)
                close()
                moveTo(670f, 840f)
                lineTo(670f, 440f)
                lineTo(880f, 440f)
                lineTo(880f, 840f)
                lineTo(670f, 840f)
                close()
            }
        }.build()
        return _Leaderboard!!
    }

@Suppress("ObjectPropertyName")
private var _Leaderboard: ImageVector? = null
