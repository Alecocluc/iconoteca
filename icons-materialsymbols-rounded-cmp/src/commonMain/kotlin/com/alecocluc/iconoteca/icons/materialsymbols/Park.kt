package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(423f, 731f)
                lineTo(177f, 731f)
                quadTo(159f, 731f, 150f, 715f)
                quadTo(141f, 699f, 152f, 684f)
                lineTo(309f, 457f)
                lineTo(272f, 457f)
                quadTo(254f, 457f, 245f, 441f)
                quadTo(236f, 425f, 247f, 410f)
                lineTo(455f, 115f)
                quadTo(460f, 109f, 466.5f, 105.5f)
                quadTo(473f, 102f, 480f, 102f)
                quadTo(487f, 102f, 493.5f, 105.5f)
                quadTo(500f, 109f, 505f, 115f)
                lineTo(713f, 410f)
                quadTo(724f, 425f, 715f, 441f)
                quadTo(706f, 457f, 688f, 457f)
                lineTo(652f, 457f)
                lineTo(808f, 684f)
                quadTo(819f, 699f, 810f, 715f)
                quadTo(801f, 731f, 783f, 731f)
                lineTo(538f, 731f)
                lineTo(538f, 850f)
                quadTo(538f, 863f, 529.5f, 871.5f)
                quadTo(521f, 880f, 508f, 880f)
                lineTo(453f, 880f)
                quadTo(440f, 880f, 431.5f, 871.5f)
                quadTo(423f, 863f, 423f, 850f)
                lineTo(423f, 731f)
                close()
                moveTo(236f, 671f)
                lineTo(425f, 671f)
                lineTo(335f, 671f)
                lineTo(625f, 671f)
                lineTo(536f, 671f)
                lineTo(725f, 671f)
                lineTo(236f, 671f)
                close()
                moveTo(236f, 671f)
                lineTo(725f, 671f)
                lineTo(536f, 397f)
                lineTo(625f, 397f)
                lineTo(480f, 191f)
                lineTo(335f, 397f)
                lineTo(425f, 397f)
                lineTo(236f, 671f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
