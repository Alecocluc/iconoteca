package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PriorityHigh: ImageVector
    get() {
        if (_PriorityHigh != null) {
            return _PriorityHigh!!
        }
        _PriorityHigh = ImageVector.Builder(
            name = "PriorityHigh",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.91f, 840f)
                quadTo(451f, 840f, 430.5f, 819.41f)
                quadTo(410f, 798.82f, 410f, 769.91f)
                quadTo(410f, 741f, 430.59f, 720.5f)
                quadTo(451.18f, 700f, 480.09f, 700f)
                quadTo(509f, 700f, 529.5f, 720.59f)
                quadTo(550f, 741.18f, 550f, 770.09f)
                quadTo(550f, 799f, 529.41f, 819.5f)
                quadTo(508.82f, 840f, 479.91f, 840f)
                close()
                moveTo(479.91f, 600f)
                quadTo(451f, 600f, 430.5f, 579.44f)
                quadTo(410f, 558.87f, 410f, 530f)
                lineTo(410f, 190f)
                quadTo(410f, 161.12f, 430.59f, 140.56f)
                quadTo(451.18f, 120f, 480.09f, 120f)
                quadTo(509f, 120f, 529.5f, 140.56f)
                quadTo(550f, 161.12f, 550f, 190f)
                lineTo(550f, 530f)
                quadTo(550f, 558.87f, 529.41f, 579.44f)
                quadTo(508.82f, 600f, 479.91f, 600f)
                close()
            }
        }.build()
        return _PriorityHigh!!
    }

@Suppress("ObjectPropertyName")
private var _PriorityHigh: ImageVector? = null
