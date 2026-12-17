package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Print: ImageVector
    get() {
        if (_Print != null) {
            return _Print!!
        }
        _Print = ImageVector.Builder(
            name = "Print",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(140f, 372f)
                lineTo(820f, 372f)
                lineTo(140f, 372f)
                close()
                moveTo(739f, 467f)
                quadTo(751f, 467f, 760f, 458f)
                quadTo(769f, 449f, 769f, 437f)
                quadTo(769f, 425f, 760f, 416f)
                quadTo(751f, 407f, 739f, 407f)
                quadTo(727f, 407f, 718f, 416f)
                quadTo(709f, 425f, 709f, 437f)
                quadTo(709f, 449f, 718f, 458f)
                quadTo(727f, 467f, 739f, 467f)
                close()
                moveTo(658f, 780f)
                lineTo(658f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                lineTo(658f, 780f)
                close()
                moveTo(718f, 840f)
                lineTo(242f, 840f)
                lineTo(242f, 664f)
                lineTo(80f, 664f)
                lineTo(80f, 418f)
                quadTo(80f, 372.95f, 110.5f, 342.47f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(774f, 312f)
                quadTo(819.05f, 312f, 849.53f, 342.47f)
                quadTo(880f, 372.95f, 880f, 418f)
                lineTo(880f, 664f)
                lineTo(718f, 664f)
                lineTo(718f, 840f)
                close()
                moveTo(820f, 604f)
                lineTo(820f, 417.79f)
                quadTo(820f, 398f, 806.78f, 385f)
                quadTo(793.55f, 372f, 774f, 372f)
                lineTo(186f, 372f)
                quadTo(166.45f, 372f, 153.23f, 385.22f)
                quadTo(140f, 398.45f, 140f, 418f)
                lineTo(140f, 604f)
                lineTo(242f, 604f)
                lineTo(242f, 528f)
                lineTo(718f, 528f)
                lineTo(718f, 604f)
                lineTo(820f, 604f)
                close()
            }
        }.build()
        return _Print!!
    }

@Suppress("ObjectPropertyName")
private var _Print: ImageVector? = null
