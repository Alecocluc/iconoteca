package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SpatialSpeaker: ImageVector
    get() {
        if (_SpatialSpeaker != null) {
            return _SpatialSpeaker!!
        }
        _SpatialSpeaker = ImageVector.Builder(
            name = "SpatialSpeaker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(341f, 880f)
                quadTo(216f, 880f, 128f, 793f)
                quadTo(40f, 706f, 40f, 581f)
                lineTo(100f, 581f)
                quadTo(100f, 681f, 170.5f, 750.5f)
                quadTo(241f, 820f, 341f, 820f)
                lineTo(341f, 880f)
                close()
                moveTo(341f, 740f)
                quadTo(274f, 740f, 227f, 693.5f)
                quadTo(180f, 647f, 180f, 581f)
                lineTo(240f, 581f)
                quadTo(240f, 623f, 269.5f, 651.5f)
                quadTo(299f, 680f, 341f, 680f)
                lineTo(341f, 740f)
                close()
                moveTo(384f, 601f)
                quadTo(360f, 601f, 342f, 583f)
                quadTo(324f, 565f, 324f, 541f)
                lineTo(324f, 180f)
                quadTo(324f, 156f, 342f, 138f)
                quadTo(360f, 120f, 384f, 120f)
                lineTo(577f, 120f)
                quadTo(601f, 120f, 619f, 138f)
                quadTo(637f, 156f, 637f, 180f)
                lineTo(637f, 541f)
                quadTo(637f, 565f, 619f, 583f)
                quadTo(601f, 601f, 577f, 601f)
                lineTo(384f, 601f)
                close()
                moveTo(619f, 740f)
                lineTo(619f, 680f)
                quadTo(661f, 680f, 690.5f, 651.5f)
                quadTo(720f, 623f, 720f, 581f)
                lineTo(780f, 581f)
                quadTo(780f, 647f, 733f, 693.5f)
                quadTo(686f, 740f, 619f, 740f)
                close()
                moveTo(619f, 880f)
                lineTo(619f, 820f)
                quadTo(719f, 820f, 789.5f, 750.5f)
                quadTo(860f, 681f, 860f, 581f)
                lineTo(920f, 581f)
                quadTo(920f, 706f, 832f, 793f)
                quadTo(744f, 880f, 619f, 880f)
                close()
            }
        }.build()
        return _SpatialSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialSpeaker: ImageVector? = null
