package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EmergencyHeat: ImageVector
    get() {
        if (_EmergencyHeat != null) {
            return _EmergencyHeat!!
        }
        _EmergencyHeat = ImageVector.Builder(
            name = "EmergencyHeat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 560f)
                quadTo(120f, 455f, 170f, 373f)
                quadTo(220f, 291f, 280f, 235f)
                quadTo(340f, 179f, 390f, 149.5f)
                lineTo(440f, 120f)
                lineTo(440f, 252f)
                quadTo(440f, 289f, 465f, 310.5f)
                quadTo(490f, 332f, 521f, 332f)
                quadTo(538f, 332f, 553.5f, 325f)
                quadTo(569f, 318f, 582f, 302f)
                lineTo(600f, 280f)
                quadTo(672f, 322f, 716f, 396.5f)
                quadTo(760f, 471f, 760f, 560f)
                quadTo(760f, 655f, 711f, 731.5f)
                quadTo(662f, 808f, 582f, 847f)
                quadTo(605f, 821f, 617.5f, 789f)
                quadTo(630f, 757f, 630f, 722f)
                quadTo(630f, 684f, 616f, 650.5f)
                quadTo(602f, 617f, 575f, 590f)
                lineTo(440f, 458f)
                lineTo(306f, 590f)
                quadTo(278f, 617f, 264f, 650.5f)
                quadTo(250f, 684f, 250f, 722f)
                quadTo(250f, 757f, 262.5f, 789f)
                quadTo(275f, 821f, 298f, 847f)
                quadTo(218f, 808f, 169f, 731.5f)
                quadTo(120f, 655f, 120f, 560f)
                close()
                moveTo(440f, 542f)
                lineTo(532f, 632f)
                quadTo(550f, 650f, 560f, 673f)
                quadTo(570f, 696f, 570f, 722f)
                quadTo(570f, 775f, 532f, 812.5f)
                quadTo(494f, 850f, 440f, 850f)
                quadTo(386f, 850f, 348f, 812.5f)
                quadTo(310f, 775f, 310f, 722f)
                quadTo(310f, 696f, 319.5f, 673f)
                quadTo(329f, 650f, 348f, 632f)
                lineTo(440f, 542f)
                close()
                moveTo(850f, 430f)
                quadTo(838f, 430f, 829f, 421f)
                quadTo(820f, 412f, 820f, 400f)
                quadTo(820f, 387f, 829f, 378.5f)
                quadTo(838f, 370f, 850f, 370f)
                quadTo(863f, 370f, 871.5f, 378.5f)
                quadTo(880f, 387f, 880f, 400f)
                quadTo(880f, 412f, 871.5f, 421f)
                quadTo(863f, 430f, 850f, 430f)
                close()
                moveTo(820f, 310f)
                lineTo(820f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 310f)
                lineTo(820f, 310f)
                close()
            }
        }.build()
        return _EmergencyHeat!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyHeat: ImageVector? = null
