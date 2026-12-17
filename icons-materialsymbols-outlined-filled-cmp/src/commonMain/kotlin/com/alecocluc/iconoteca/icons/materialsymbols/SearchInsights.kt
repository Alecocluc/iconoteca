package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SearchInsights: ImageVector
    get() {
        if (_SearchInsights != null) {
            return _SearchInsights!!
        }
        _SearchInsights = ImageVector.Builder(
            name = "SearchInsights",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400.06f, 660f)
                quadTo(508f, 660f, 584.5f, 583.87f)
                quadTo(661f, 507.75f, 661f, 399f)
                quadTo(661f, 291.08f, 584.5f, 215.54f)
                quadTo(508f, 140f, 400.06f, 140f)
                quadTo(292.12f, 140f, 216.56f, 215.54f)
                quadTo(141f, 291.08f, 141f, 399f)
                quadTo(141f, 507.75f, 216.56f, 583.87f)
                quadTo(292.12f, 660f, 400.06f, 660f)
                close()
                moveTo(371f, 512f)
                lineTo(371f, 245f)
                lineTo(431f, 245f)
                lineTo(431f, 512f)
                lineTo(371f, 512f)
                close()
                moveTo(226f, 512f)
                lineTo(226f, 328f)
                lineTo(286f, 328f)
                lineTo(286f, 512f)
                lineTo(226f, 512f)
                close()
                moveTo(516f, 512f)
                lineTo(516f, 369f)
                lineTo(576f, 369f)
                lineTo(576f, 512f)
                lineTo(516f, 512f)
                close()
                moveTo(838f, 880f)
                lineTo(605f, 646f)
                quadTo(563f, 681f, 510.76f, 700.5f)
                quadTo(458.51f, 720f, 400f, 720f)
                quadTo(267f, 720f, 174f, 626.5f)
                quadTo(81f, 533f, 81f, 399.3f)
                quadTo(81f, 265.59f, 173.8f, 172.8f)
                quadTo(266.59f, 80f, 400.3f, 80f)
                quadTo(534f, 80f, 627.5f, 173f)
                quadTo(721f, 266f, 721f, 399f)
                quadTo(721f, 457.51f, 701.5f, 509.76f)
                quadTo(682f, 562f, 647f, 604f)
                lineTo(880f, 837f)
                lineTo(838f, 880f)
                close()
            }
        }.build()
        return _SearchInsights!!
    }

@Suppress("ObjectPropertyName")
private var _SearchInsights: ImageVector? = null
