package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FilterRetrolux: ImageVector
    get() {
        if (_FilterRetrolux != null) {
            return _FilterRetrolux!!
        }
        _FilterRetrolux = ImageVector.Builder(
            name = "FilterRetrolux",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(601f, 879f)
                lineTo(503f, 781f)
                quadTo(495f, 828f, 461f, 854f)
                quadTo(427f, 880f, 379f, 880f)
                quadTo(323f, 880f, 287f, 844f)
                quadTo(251f, 808f, 251f, 752f)
                quadTo(251f, 696f, 287f, 660f)
                quadTo(323f, 624f, 379f, 624f)
                quadTo(399f, 624f, 416f, 628f)
                quadTo(433f, 632f, 447f, 640f)
                lineTo(240f, 320f)
                lineTo(480f, 80f)
                lineTo(720f, 320f)
                lineTo(512f, 642f)
                lineTo(512f, 702f)
                lineTo(645f, 835f)
                lineTo(601f, 879f)
                close()
                moveTo(428f, 801f)
                quadTo(447f, 782f, 447f, 752f)
                quadTo(447f, 722f, 428f, 703f)
                quadTo(409f, 684f, 379f, 684f)
                quadTo(349f, 684f, 330f, 703f)
                quadTo(311f, 722f, 311f, 752f)
                quadTo(311f, 782f, 330f, 801f)
                quadTo(349f, 820f, 379f, 820f)
                quadTo(409f, 820f, 428f, 801f)
                close()
                moveTo(480f, 583f)
                lineTo(640f, 326f)
                lineTo(480f, 166f)
                lineTo(320f, 326f)
                lineTo(480f, 583f)
                close()
                moveTo(480f, 374f)
                close()
            }
        }.build()
        return _FilterRetrolux!!
    }

@Suppress("ObjectPropertyName")
private var _FilterRetrolux: ImageVector? = null
