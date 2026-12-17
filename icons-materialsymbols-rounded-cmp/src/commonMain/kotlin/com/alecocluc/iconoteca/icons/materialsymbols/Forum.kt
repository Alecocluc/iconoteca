package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Forum: ImageVector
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
                moveTo(850.33f, 837f)
                quadTo(845f, 837f, 839.5f, 835f)
                quadTo(834f, 833f, 829f, 828f)
                lineTo(721f, 720f)
                lineTo(300f, 720f)
                quadTo(275.25f, 720f, 257.63f, 702.37f)
                quadTo(240f, 684.75f, 240f, 660f)
                lineTo(240f, 580f)
                lineTo(680f, 580f)
                quadTo(704.75f, 580f, 722.38f, 562.37f)
                quadTo(740f, 544.75f, 740f, 520f)
                lineTo(740f, 240f)
                lineTo(820f, 240f)
                quadTo(844.75f, 240f, 862.38f, 257.62f)
                quadTo(880f, 275.25f, 880f, 300f)
                lineTo(880f, 807f)
                quadTo(880f, 821f, 870.5f, 829f)
                quadTo(861f, 837f, 850.33f, 837f)
                close()
                moveTo(140f, 535f)
                lineTo(215f, 460f)
                lineTo(620f, 460f)
                lineTo(620f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 535f)
                close()
                moveTo(109.67f, 638f)
                quadTo(99f, 638f, 89.5f, 630f)
                quadTo(80f, 622f, 80f, 608f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(620f, 80f)
                quadTo(644.75f, 80f, 662.38f, 97.62f)
                quadTo(680f, 115.25f, 680f, 140f)
                lineTo(680f, 460f)
                quadTo(680f, 484.75f, 662.38f, 502.37f)
                quadTo(644.75f, 520f, 620f, 520f)
                lineTo(240f, 520f)
                lineTo(131f, 629f)
                quadTo(126f, 634f, 120.5f, 636f)
                quadTo(115f, 638f, 109.67f, 638f)
                close()
                moveTo(140f, 460f)
                lineTo(140f, 140f)
                lineTo(140f, 460f)
                close()
            }
        }.build()
        return _Forum!!
    }

@Suppress("ObjectPropertyName")
private var _Forum: ImageVector? = null
