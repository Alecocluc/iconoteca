package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Forum: ImageVector
    get() {
        if (_Forum != null) {
            return _Forum!!
        }
        _Forum = ImageVector.Builder(
            name = "Forum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(850f, 837f)
                quadTo(845f, 837f, 839.5f, 835f)
                quadTo(834f, 833f, 829f, 828f)
                lineTo(721f, 720f)
                lineTo(300f, 720f)
                quadTo(275f, 720f, 257.5f, 702.5f)
                quadTo(240f, 685f, 240f, 660f)
                lineTo(240f, 580f)
                lineTo(680f, 580f)
                quadTo(705f, 580f, 722.5f, 562.5f)
                quadTo(740f, 545f, 740f, 520f)
                lineTo(740f, 240f)
                lineTo(820f, 240f)
                quadTo(845f, 240f, 862.5f, 257.5f)
                quadTo(880f, 275f, 880f, 300f)
                lineTo(880f, 807f)
                quadTo(880f, 821f, 870.5f, 829f)
                quadTo(861f, 837f, 850f, 837f)
                close()
                moveTo(110f, 638f)
                quadTo(99f, 638f, 89.5f, 630f)
                quadTo(80f, 622f, 80f, 608f)
                lineTo(80f, 140f)
                quadTo(80f, 115f, 97.5f, 97.5f)
                quadTo(115f, 80f, 140f, 80f)
                lineTo(620f, 80f)
                quadTo(645f, 80f, 662.5f, 97.5f)
                quadTo(680f, 115f, 680f, 140f)
                lineTo(680f, 460f)
                quadTo(680f, 485f, 662.5f, 502.5f)
                quadTo(645f, 520f, 620f, 520f)
                lineTo(240f, 520f)
                lineTo(131f, 629f)
                quadTo(126f, 634f, 120.5f, 636f)
                quadTo(115f, 638f, 110f, 638f)
                close()
            }
        }.build()
        return _Forum!!
    }

@Suppress("ObjectPropertyName")
private var _Forum: ImageVector? = null
