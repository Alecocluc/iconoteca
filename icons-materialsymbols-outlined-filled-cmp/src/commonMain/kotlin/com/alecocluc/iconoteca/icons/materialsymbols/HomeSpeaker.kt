package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HomeSpeaker: ImageVector
    get() {
        if (_HomeSpeaker != null) {
            return _HomeSpeaker!!
        }
        _HomeSpeaker = ImageVector.Builder(
            name = "HomeSpeaker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 492f)
                lineTo(282f, 238f)
                quadTo(284f, 230f, 288f, 224f)
                quadTo(292f, 218f, 300f, 215f)
                lineTo(630f, 83f)
                quadTo(644f, 78f, 656.5f, 85f)
                quadTo(669f, 92f, 671f, 107f)
                lineTo(717f, 492f)
                lineTo(246f, 492f)
                close()
                moveTo(375f, 840f)
                quadTo(303f, 840f, 258f, 785.5f)
                quadTo(213f, 731f, 223f, 659f)
                lineTo(238f, 552f)
                lineTo(725f, 552f)
                lineTo(738f, 663f)
                quadTo(746f, 733f, 701f, 786.5f)
                quadTo(656f, 840f, 585f, 840f)
                lineTo(375f, 840f)
                close()
            }
        }.build()
        return _HomeSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _HomeSpeaker: ImageVector? = null
