package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PianoOff: ImageVector
    get() {
        if (_PianoOff != null) {
            return _PianoOff!!
        }
        _PianoOff = ImageVector.Builder(
            name = "PianoOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 877f)
                lineTo(754f, 840f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 206f)
                lineTo(82f, 168f)
                quadTo(73f, 158.93f, 73f, 146.47f)
                quadTo(73f, 134f, 82.05f, 125f)
                quadTo(91.11f, 116f, 103.55f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
                moveTo(840f, 754f)
                lineTo(780f, 694f)
                lineTo(780f, 180f)
                lineTo(673f, 180f)
                lineTo(673f, 540f)
                quadTo(673f, 549f, 668f, 557f)
                quadTo(663f, 565f, 654f, 568f)
                lineTo(533f, 447f)
                lineTo(533f, 180f)
                lineTo(427f, 180f)
                lineTo(427f, 341f)
                lineTo(206f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 754f)
                close()
                moveTo(180f, 780f)
                lineTo(337f, 780f)
                lineTo(337f, 570f)
                lineTo(317f, 570f)
                quadTo(304.25f, 570f, 295.63f, 561.37f)
                quadTo(287f, 552.75f, 287f, 540f)
                lineTo(287f, 373f)
                lineTo(180f, 266f)
                lineTo(180f, 780f)
                close()
                moveTo(377f, 780f)
                lineTo(583f, 780f)
                lineTo(583f, 669f)
                lineTo(427f, 513f)
                lineTo(427f, 540f)
                quadTo(427f, 553f, 418.5f, 561.5f)
                quadTo(410f, 570f, 397f, 570f)
                lineTo(377f, 570f)
                lineTo(377f, 780f)
                close()
                moveTo(623f, 780f)
                lineTo(694f, 780f)
                lineTo(623f, 709f)
                lineTo(623f, 780f)
                close()
            }
        }.build()
        return _PianoOff!!
    }

@Suppress("ObjectPropertyName")
private var _PianoOff: ImageVector? = null
