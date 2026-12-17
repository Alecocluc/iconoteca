package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EmergencyShare: ImageVector
    get() {
        if (_EmergencyShare != null) {
            return _EmergencyShare!!
        }
        _EmergencyShare = ImageVector.Builder(
            name = "EmergencyShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 960f)
                quadTo(359f, 857f, 299.5f, 769f)
                quadTo(240f, 681f, 240f, 606f)
                quadTo(240f, 504f, 309.5f, 432f)
                quadTo(379f, 360f, 480f, 360f)
                quadTo(581f, 360f, 650.5f, 432f)
                quadTo(720f, 504f, 720f, 606f)
                quadTo(720f, 681f, 660.5f, 769f)
                quadTo(601f, 857f, 480f, 960f)
                close()
                moveTo(515.5f, 635.5f)
                quadTo(530f, 621f, 530f, 600f)
                quadTo(530f, 579f, 515.5f, 564.5f)
                quadTo(501f, 550f, 480f, 550f)
                quadTo(459f, 550f, 444.5f, 564.5f)
                quadTo(430f, 579f, 430f, 600f)
                quadTo(430f, 621f, 444.5f, 635.5f)
                quadTo(459f, 650f, 480f, 650f)
                quadTo(501f, 650f, 515.5f, 635.5f)
                close()
                moveTo(332f, 291f)
                lineTo(290f, 249f)
                quadTo(328f, 211f, 377.5f, 190.5f)
                quadTo(427f, 170f, 481f, 170f)
                quadTo(535f, 170f, 584.5f, 190.5f)
                quadTo(634f, 211f, 672f, 249f)
                lineTo(630f, 291f)
                quadTo(601f, 262f, 562f, 246f)
                quadTo(523f, 230f, 481f, 230f)
                quadTo(439f, 230f, 400f, 246f)
                quadTo(361f, 262f, 332f, 291f)
                close()
                moveTo(220f, 178f)
                lineTo(177f, 137f)
                quadTo(238f, 77f, 316.5f, 43.5f)
                quadTo(395f, 10f, 481f, 10f)
                quadTo(567f, 10f, 646f, 43.5f)
                quadTo(725f, 77f, 786f, 137f)
                lineTo(743f, 179f)
                quadTo(690f, 126f, 622.5f, 98f)
                quadTo(555f, 70f, 481f, 70f)
                quadTo(407f, 70f, 339.5f, 97.5f)
                quadTo(272f, 125f, 220f, 178f)
                close()
            }
        }.build()
        return _EmergencyShare!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyShare: ImageVector? = null
