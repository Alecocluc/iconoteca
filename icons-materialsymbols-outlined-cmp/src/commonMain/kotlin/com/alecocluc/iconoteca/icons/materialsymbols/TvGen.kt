package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TvGen: ImageVector
    get() {
        if (_TvGen != null) {
            return _TvGen!!
        }
        _TvGen = ImageVector.Builder(
            name = "TvGen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170f, 840f)
                lineTo(170f, 760f)
                lineTo(140f, 760f)
                quadTo(115.25f, 760f, 97.63f, 742.37f)
                quadTo(80f, 724.75f, 80f, 700f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844.75f, 160f, 862.38f, 177.62f)
                quadTo(880f, 195.25f, 880f, 220f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(790f, 760f)
                lineTo(790f, 840f)
                lineTo(767f, 840f)
                lineTo(741f, 760f)
                lineTo(220f, 760f)
                lineTo(193f, 840f)
                lineTo(170f, 840f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 700f)
                close()
                moveTo(480f, 460f)
                close()
            }
        }.build()
        return _TvGen!!
    }

@Suppress("ObjectPropertyName")
private var _TvGen: ImageVector? = null
