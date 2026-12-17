package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SpaceBar: ImageVector
    get() {
        if (_SpaceBar != null) {
            return _SpaceBar!!
        }
        _SpaceBar = ImageVector.Builder(
            name = "SpaceBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 600f)
                quadTo(195.25f, 600f, 177.63f, 582.37f)
                quadTo(160f, 564.75f, 160f, 540f)
                lineTo(160f, 390f)
                quadTo(160f, 377.25f, 168.68f, 368.62f)
                quadTo(177.35f, 360f, 190.18f, 360f)
                quadTo(203f, 360f, 211.5f, 368.62f)
                quadTo(220f, 377.25f, 220f, 390f)
                lineTo(220f, 540f)
                lineTo(740f, 540f)
                lineTo(740f, 390f)
                quadTo(740f, 377.25f, 748.68f, 368.62f)
                quadTo(757.35f, 360f, 770.18f, 360f)
                quadTo(783f, 360f, 791.5f, 368.62f)
                quadTo(800f, 377.25f, 800f, 390f)
                lineTo(800f, 540f)
                quadTo(800f, 564.75f, 782.38f, 582.37f)
                quadTo(764.75f, 600f, 740f, 600f)
                lineTo(220f, 600f)
                close()
            }
        }.build()
        return _SpaceBar!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceBar: ImageVector? = null
