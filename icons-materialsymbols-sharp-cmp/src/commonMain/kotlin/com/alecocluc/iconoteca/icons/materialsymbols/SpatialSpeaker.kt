package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SpatialSpeaker: ImageVector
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
                quadTo(216f, 880f, 128f, 793.1f)
                quadTo(40f, 706.21f, 40f, 581f)
                lineTo(100f, 581f)
                quadTo(100f, 681f, 170.29f, 750.5f)
                quadTo(240.58f, 820f, 341f, 820f)
                lineTo(341f, 880f)
                close()
                moveTo(341f, 740f)
                quadTo(274f, 740f, 227f, 693.62f)
                quadTo(180f, 647.25f, 180f, 581f)
                lineTo(240f, 581f)
                quadTo(240f, 623f, 269.29f, 651.5f)
                quadTo(298.58f, 680f, 341f, 680f)
                lineTo(341f, 740f)
                close()
                moveTo(324f, 601f)
                lineTo(324f, 120f)
                lineTo(637f, 120f)
                lineTo(637f, 601f)
                lineTo(324f, 601f)
                close()
                moveTo(384f, 541f)
                lineTo(577f, 541f)
                lineTo(577f, 180f)
                lineTo(384f, 180f)
                lineTo(384f, 541f)
                close()
                moveTo(619f, 740f)
                lineTo(619f, 680f)
                quadTo(661f, 680f, 690.5f, 651.29f)
                quadTo(720f, 622.58f, 720f, 581f)
                lineTo(780f, 581f)
                quadTo(780f, 647f, 733.04f, 693.5f)
                quadTo(686.08f, 740f, 619f, 740f)
                close()
                moveTo(619f, 880f)
                lineTo(619f, 820f)
                quadTo(719f, 820f, 789.5f, 750.29f)
                quadTo(860f, 680.58f, 860f, 581f)
                lineTo(920f, 581f)
                quadTo(920f, 706f, 832f, 793f)
                quadTo(744f, 880f, 619f, 880f)
                close()
                moveTo(384f, 541f)
                lineTo(577f, 541f)
                lineTo(384f, 541f)
                close()
            }
        }.build()
        return _SpatialSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialSpeaker: ImageVector? = null
