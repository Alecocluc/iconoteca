package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PrintLock: ImageVector
    get() {
        if (_PrintLock != null) {
            return _PrintLock!!
        }
        _PrintLock = ImageVector.Builder(
            name = "PrintLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(650f, 840f)
                lineTo(650f, 650f)
                lineTo(690f, 650f)
                lineTo(690f, 605f)
                quadTo(690f, 574.06f, 712.04f, 552.03f)
                quadTo(734.09f, 530f, 765.04f, 530f)
                quadTo(796f, 530f, 818f, 552.03f)
                quadTo(840f, 574.06f, 840f, 605f)
                lineTo(840f, 650f)
                lineTo(880f, 650f)
                lineTo(880f, 840f)
                lineTo(650f, 840f)
                close()
                moveTo(720f, 650f)
                lineTo(810f, 650f)
                lineTo(810f, 605.09f)
                quadTo(810f, 586f, 797.09f, 573f)
                quadTo(784.18f, 560f, 765.09f, 560f)
                quadTo(746f, 560f, 733f, 572.94f)
                quadTo(720f, 585.87f, 720f, 605f)
                lineTo(720f, 650f)
                close()
                moveTo(140f, 372f)
                lineTo(820f, 372f)
                lineTo(140f, 372f)
                close()
                moveTo(242f, 840f)
                lineTo(242f, 664f)
                lineTo(80f, 664f)
                lineTo(80f, 312f)
                lineTo(880f, 312f)
                lineTo(880f, 505f)
                quadTo(866f, 496f, 851.5f, 489.5f)
                quadTo(837f, 483f, 820f, 478f)
                lineTo(820f, 372f)
                lineTo(140f, 372f)
                lineTo(140f, 604f)
                lineTo(242f, 604f)
                lineTo(242f, 528f)
                lineTo(618f, 528f)
                quadTo(603.9f, 540.82f, 592.45f, 555.91f)
                quadTo(581f, 571f, 572f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                lineTo(569f, 780f)
                quadTo(577f, 797f, 587.5f, 812f)
                quadTo(598f, 827f, 612f, 840f)
                lineTo(242f, 840f)
                close()
                moveTo(658f, 312f)
                lineTo(658f, 180f)
                lineTo(302f, 180f)
                lineTo(302f, 312f)
                lineTo(242f, 312f)
                lineTo(242f, 120f)
                lineTo(718f, 120f)
                lineTo(718f, 312f)
                lineTo(658f, 312f)
                close()
            }
        }.build()
        return _PrintLock!!
    }

@Suppress("ObjectPropertyName")
private var _PrintLock: ImageVector? = null
