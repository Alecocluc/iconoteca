package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Euro: ImageVector
    get() {
        if (_Euro != null) {
            return _Euro!!
        }
        _Euro = ImageVector.Builder(
            name = "Euro",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 840f)
                quadTo(485f, 840f, 387.5f, 772.5f)
                quadTo(290f, 705f, 255f, 590f)
                lineTo(120f, 590f)
                lineTo(120f, 530f)
                lineTo(243f, 530f)
                quadTo(239f, 502f, 239.5f, 480f)
                quadTo(240f, 458f, 243f, 430f)
                lineTo(120f, 430f)
                lineTo(120f, 370f)
                lineTo(255f, 370f)
                quadTo(290f, 255f, 387.5f, 187.5f)
                quadTo(485f, 120f, 600f, 120f)
                quadTo(669f, 120f, 729.5f, 143.5f)
                quadTo(790f, 167f, 840f, 212f)
                lineTo(797f, 254f)
                quadTo(756f, 218f, 705f, 199f)
                quadTo(654f, 180f, 600f, 180f)
                quadTo(506f, 180f, 428.5f, 232.5f)
                quadTo(351f, 285f, 319f, 370f)
                lineTo(600f, 370f)
                lineTo(600f, 430f)
                lineTo(304f, 430f)
                quadTo(299f, 457f, 299f, 480f)
                quadTo(299f, 503f, 304f, 530f)
                lineTo(600f, 530f)
                lineTo(600f, 590f)
                lineTo(319f, 590f)
                quadTo(351f, 675f, 428.5f, 727.5f)
                quadTo(506f, 780f, 600f, 780f)
                quadTo(653f, 780f, 704f, 762f)
                quadTo(755f, 744f, 798f, 706f)
                lineTo(840f, 748f)
                quadTo(796f, 790f, 733f, 815f)
                quadTo(670f, 840f, 600f, 840f)
                close()
            }
        }.build()
        return _Euro!!
    }

@Suppress("ObjectPropertyName")
private var _Euro: ImageVector? = null
