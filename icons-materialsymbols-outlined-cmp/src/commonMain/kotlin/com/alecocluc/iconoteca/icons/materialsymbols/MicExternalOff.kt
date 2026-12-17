package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MicExternalOff: ImageVector
    get() {
        if (_MicExternalOff != null) {
            return _MicExternalOff!!
        }
        _MicExternalOff = ImageVector.Builder(
            name = "MicExternalOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(356f, 277f)
                lineTo(193f, 114f)
                quadTo(210f, 97f, 230.5f, 88.5f)
                quadTo(251f, 80f, 274f, 80f)
                quadTo(322f, 80f, 355f, 113.5f)
                quadTo(388f, 147f, 388f, 195f)
                quadTo(388f, 221f, 380f, 242f)
                quadTo(372f, 263f, 356f, 277f)
                close()
                moveTo(800f, 720f)
                lineTo(740f, 660f)
                lineTo(740f, 234f)
                quadTo(740f, 195f, 712f, 167.5f)
                quadTo(684f, 140f, 645f, 140f)
                quadTo(606f, 140f, 578f, 167.5f)
                quadTo(550f, 195f, 550f, 234f)
                lineTo(550f, 471f)
                lineTo(490f, 411f)
                lineTo(490f, 234f)
                quadTo(490f, 170f, 535.5f, 125f)
                quadTo(581f, 80f, 645f, 80f)
                quadTo(709f, 80f, 754.5f, 125f)
                quadTo(800f, 170f, 800f, 234f)
                lineTo(800f, 720f)
                close()
                moveTo(834f, 924f)
                lineTo(550f, 640f)
                lineTo(550f, 725f)
                quadTo(550f, 790f, 505f, 835f)
                quadTo(460f, 880f, 396f, 880f)
                quadTo(331f, 880f, 286f, 835f)
                quadTo(241f, 790f, 241f, 725f)
                lineTo(207f, 725f)
                lineTo(167f, 309f)
                lineTo(218f, 309f)
                lineTo(28f, 118f)
                lineTo(70f, 76f)
                lineTo(876f, 882f)
                lineTo(834f, 924f)
                close()
                moveTo(261f, 665f)
                lineTo(287f, 665f)
                lineTo(312f, 403f)
                lineTo(277f, 369f)
                lineTo(233f, 369f)
                lineTo(261f, 665f)
                close()
                moveTo(462.5f, 792f)
                quadTo(490f, 764f, 490f, 725f)
                lineTo(490f, 580f)
                lineTo(367f, 457f)
                lineTo(341f, 725f)
                lineTo(301f, 725f)
                quadTo(301f, 764f, 329f, 792f)
                quadTo(357f, 820f, 396f, 820f)
                quadTo(435f, 820f, 462.5f, 792f)
                close()
                moveTo(261f, 369f)
                lineTo(233f, 369f)
                lineTo(312f, 369f)
                lineTo(261f, 369f)
                close()
            }
        }.build()
        return _MicExternalOff!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOff: ImageVector? = null
