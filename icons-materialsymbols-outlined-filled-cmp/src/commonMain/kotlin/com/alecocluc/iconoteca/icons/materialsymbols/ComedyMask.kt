package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ComedyMask: ImageVector
    get() {
        if (_ComedyMask != null) {
            return _ComedyMask!!
        }
        _ComedyMask = ImageVector.Builder(
            name = "ComedyMask",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(589f, 629.76f)
                quadTo(634f, 584.52f, 634f, 521f)
                lineTo(326f, 521f)
                quadTo(326f, 585f, 371f, 630f)
                quadTo(416f, 675f, 480f, 675f)
                quadTo(544f, 675f, 589f, 629.76f)
                close()
                moveTo(480f, 880f)
                quadTo(405f, 880f, 339.5f, 851.5f)
                quadTo(274f, 823f, 225.5f, 774.5f)
                quadTo(177f, 726f, 148.5f, 660.5f)
                quadTo(120f, 595f, 120f, 521f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 521f)
                quadTo(840f, 595f, 811.5f, 660.5f)
                quadTo(783f, 726f, 734.5f, 774.5f)
                quadTo(686f, 823f, 620.5f, 851.5f)
                quadTo(555f, 880f, 480f, 880f)
                close()
                moveTo(285f, 357f)
                lineTo(427f, 357f)
                quadTo(427f, 328f, 406.2f, 307f)
                quadTo(385.41f, 286f, 356.2f, 286f)
                quadTo(327f, 286f, 306f, 306.86f)
                quadTo(285f, 327.71f, 285f, 357f)
                close()
                moveTo(532f, 357f)
                lineTo(675f, 357f)
                quadTo(675f, 328f, 654.14f, 307f)
                quadTo(633.29f, 286f, 604f, 286f)
                quadTo(574.3f, 286f, 553.15f, 306.86f)
                quadTo(532f, 327.71f, 532f, 357f)
                close()
            }
        }.build()
        return _ComedyMask!!
    }

@Suppress("ObjectPropertyName")
private var _ComedyMask: ImageVector? = null
