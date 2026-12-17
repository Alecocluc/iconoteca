package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PrintError: ImageVector
    get() {
        if (_PrintError != null) {
            return _PrintError!!
        }
        _PrintError = ImageVector.Builder(
            name = "PrintError",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 840f)
                lineTo(242f, 664f)
                lineTo(80f, 664f)
                lineTo(80f, 418f)
                quadTo(80f, 372.95f, 110.5f, 342.47f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(774f, 312f)
                quadTo(806f, 312f, 831.5f, 328.5f)
                quadTo(857f, 345f, 870f, 372f)
                lineTo(186f, 372f)
                quadTo(166.45f, 372f, 153.23f, 385.22f)
                quadTo(140f, 398.45f, 140f, 418f)
                lineTo(140f, 604f)
                lineTo(242f, 604f)
                lineTo(242f, 528f)
                lineTo(670f, 528f)
                lineTo(670f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                lineTo(670f, 780f)
                lineTo(670f, 840f)
                lineTo(242f, 840f)
                close()
                moveTo(242f, 312f)
                lineTo(242f, 120f)
                lineTo(718f, 120f)
                lineTo(718f, 312f)
                lineTo(658f, 312f)
                lineTo(658f, 180f)
                lineTo(302f, 180f)
                lineTo(302f, 312f)
                lineTo(242f, 312f)
                close()
                moveTo(738.5f, 831f)
                quadTo(730f, 822f, 730f, 809.5f)
                quadTo(730f, 797f, 739f, 788.5f)
                quadTo(748f, 780f, 760.5f, 780f)
                quadTo(773f, 780f, 781.5f, 788.62f)
                quadTo(790f, 797.25f, 790f, 810f)
                quadTo(790f, 822f, 781.32f, 831f)
                quadTo(772.65f, 840f, 759.82f, 840f)
                quadTo(747f, 840f, 738.5f, 831f)
                close()
                moveTo(730f, 710f)
                lineTo(730f, 432f)
                lineTo(790f, 432f)
                lineTo(790f, 710f)
                lineTo(730f, 710f)
                close()
                moveTo(140f, 372f)
                lineTo(870f, 372f)
                lineTo(140f, 372f)
                close()
            }
        }.build()
        return _PrintError!!
    }

@Suppress("ObjectPropertyName")
private var _PrintError: ImageVector? = null
