package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DiscoverTune: ImageVector
    get() {
        if (_DiscoverTune != null) {
            return _DiscoverTune!!
        }
        _DiscoverTune = ImageVector.Builder(
            name = "DiscoverTune",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 370f)
                lineTo(520f, 310f)
                lineTo(650f, 310f)
                lineTo(650f, 120f)
                lineTo(710f, 120f)
                lineTo(710f, 310f)
                lineTo(840f, 310f)
                lineTo(840f, 370f)
                lineTo(520f, 370f)
                close()
                moveTo(650f, 840f)
                lineTo(650f, 430f)
                lineTo(710f, 430f)
                lineTo(710f, 840f)
                lineTo(650f, 840f)
                close()
                moveTo(250f, 840f)
                lineTo(250f, 660f)
                lineTo(120f, 660f)
                lineTo(120f, 600f)
                lineTo(440f, 600f)
                lineTo(440f, 660f)
                lineTo(310f, 660f)
                lineTo(310f, 840f)
                lineTo(250f, 840f)
                close()
                moveTo(250f, 540f)
                lineTo(250f, 120f)
                lineTo(310f, 120f)
                lineTo(310f, 540f)
                lineTo(250f, 540f)
                close()
            }
        }.build()
        return _DiscoverTune!!
    }

@Suppress("ObjectPropertyName")
private var _DiscoverTune: ImageVector? = null
