package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DarkMode: ImageVector
    get() {
        if (_DarkMode != null) {
            return _DarkMode!!
        }
        _DarkMode = ImageVector.Builder(
            name = "DarkMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(330f, 840f, 225f, 735f)
                quadTo(120f, 630f, 120f, 480f)
                quadTo(120f, 330f, 225f, 225f)
                quadTo(330f, 120f, 480f, 120f)
                quadTo(488f, 120f, 497f, 120.5f)
                quadTo(506f, 121f, 520f, 122f)
                quadTo(484f, 154f, 464f, 201f)
                quadTo(444f, 248f, 444f, 300f)
                quadTo(444f, 390f, 507f, 453f)
                quadTo(570f, 516f, 660f, 516f)
                quadTo(712f, 516f, 759f, 497.5f)
                quadTo(806f, 479f, 838f, 446f)
                quadTo(839f, 458f, 839.5f, 465.5f)
                quadTo(840f, 473f, 840f, 480f)
                quadTo(840f, 630f, 735f, 735f)
                quadTo(630f, 840f, 480f, 840f)
                close()
                moveTo(480f, 780f)
                quadTo(589f, 780f, 670f, 712.5f)
                quadTo(751f, 645f, 771f, 554f)
                quadTo(746f, 565f, 717.33f, 570.5f)
                quadTo(688.67f, 576f, 660f, 576f)
                quadTo(545.31f, 576f, 464.66f, 495.34f)
                quadTo(384f, 414.69f, 384f, 300f)
                quadTo(384f, 276f, 389f, 248.5f)
                quadTo(394f, 221f, 407f, 186f)
                quadTo(309f, 213f, 244.5f, 295.5f)
                quadTo(180f, 378f, 180f, 480f)
                quadTo(180f, 605f, 267.5f, 692.5f)
                quadTo(355f, 780f, 480f, 780f)
                close()
                moveTo(476f, 483f)
                close()
            }
        }.build()
        return _DarkMode!!
    }

@Suppress("ObjectPropertyName")
private var _DarkMode: ImageVector? = null
