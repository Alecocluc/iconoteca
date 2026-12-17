package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InfoI: ImageVector
    get() {
        if (_InfoI != null) {
            return _InfoI!!
        }
        _InfoI = ImageVector.Builder(
            name = "InfoI",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430.5f, 239.41f)
                quadTo(410f, 218.82f, 410f, 189.91f)
                quadTo(410f, 161f, 430.59f, 140.5f)
                quadTo(451.18f, 120f, 480.09f, 120f)
                quadTo(509f, 120f, 529.5f, 140.59f)
                quadTo(550f, 161.18f, 550f, 190.09f)
                quadTo(550f, 219f, 529.41f, 239.5f)
                quadTo(508.82f, 260f, 479.91f, 260f)
                quadTo(451f, 260f, 430.5f, 239.41f)
                close()
                moveTo(444.5f, 825.42f)
                quadTo(430f, 810.83f, 430f, 790f)
                lineTo(430f, 410f)
                quadTo(430f, 389.17f, 444.62f, 374.58f)
                quadTo(459.24f, 360f, 480.12f, 360f)
                quadTo(501f, 360f, 515.5f, 374.58f)
                quadTo(530f, 389.17f, 530f, 410f)
                lineTo(530f, 790f)
                quadTo(530f, 810.83f, 515.38f, 825.42f)
                quadTo(500.76f, 840f, 479.88f, 840f)
                quadTo(459f, 840f, 444.5f, 825.42f)
                close()
            }
        }.build()
        return _InfoI!!
    }

@Suppress("ObjectPropertyName")
private var _InfoI: ImageVector? = null
