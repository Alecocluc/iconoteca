package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Gite: ImageVector
    get() {
        if (_Gite != null) {
            return _Gite!!
        }
        _Gite = ImageVector.Builder(
            name = "Gite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 760f)
                quadTo(115.25f, 760f, 97.63f, 742.37f)
                quadTo(80f, 724.75f, 80f, 700f)
                lineTo(80f, 419f)
                quadTo(80f, 406.56f, 85f, 395.28f)
                quadTo(90f, 384f, 98f, 376f)
                lineTo(216f, 258f)
                quadTo(224f, 250f, 235.28f, 245f)
                quadTo(246.56f, 240f, 259f, 240f)
                lineTo(294f, 240f)
                lineTo(294f, 190f)
                quadTo(294f, 177.25f, 302.68f, 168.62f)
                quadTo(311.35f, 160f, 324.18f, 160f)
                quadTo(337f, 160f, 345.5f, 168.62f)
                quadTo(354f, 177.25f, 354f, 190f)
                lineTo(354f, 240f)
                lineTo(701f, 240f)
                quadTo(713.44f, 240f, 724.72f, 245f)
                quadTo(736f, 250f, 744f, 258f)
                lineTo(862f, 376f)
                quadTo(870f, 384f, 875f, 395.28f)
                quadTo(880f, 406.56f, 880f, 419f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(140f, 760f)
                close()
                moveTo(640f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 419f)
                lineTo(730f, 329f)
                lineTo(640f, 419f)
                lineTo(640f, 700f)
                close()
                moveTo(580f, 700f)
                lineTo(580f, 460f)
                lineTo(140f, 460f)
                lineTo(140f, 700f)
                lineTo(580f, 700f)
                close()
            }
        }.build()
        return _Gite!!
    }

@Suppress("ObjectPropertyName")
private var _Gite: ImageVector? = null
