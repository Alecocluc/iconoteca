package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Package2: ImageVector
    get() {
        if (_Package2 != null) {
            return _Package2!!
        }
        _Package2 = ImageVector.Builder(
            name = "Package2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 806f)
                lineTo(450f, 497f)
                lineTo(180f, 341f)
                lineTo(180f, 650f)
                lineTo(450f, 806f)
                close()
                moveTo(510f, 806f)
                lineTo(780f, 650f)
                lineTo(780f, 340f)
                lineTo(510f, 497f)
                lineTo(510f, 806f)
                close()
                moveTo(450f, 875f)
                lineTo(150f, 702f)
                quadTo(136f, 694f, 128f, 680f)
                quadTo(120f, 666f, 120f, 650f)
                lineTo(120f, 310f)
                quadTo(120f, 294f, 128f, 280f)
                quadTo(136f, 266f, 150f, 258f)
                lineTo(450f, 85f)
                quadTo(464f, 77f, 480f, 77f)
                quadTo(496f, 77f, 510f, 85f)
                lineTo(810f, 258f)
                quadTo(824f, 266f, 832f, 280f)
                quadTo(840f, 294f, 840f, 310f)
                lineTo(840f, 650f)
                quadTo(840f, 666f, 832f, 680f)
                quadTo(824f, 694f, 810f, 702f)
                lineTo(510f, 875f)
                quadTo(496f, 883f, 480f, 883f)
                quadTo(464f, 883f, 450f, 875f)
                close()
                moveTo(644f, 350f)
                lineTo(746f, 291f)
                lineTo(480f, 137f)
                lineTo(378f, 196f)
                lineTo(644f, 350f)
                close()
                moveTo(480f, 446f)
                lineTo(584f, 385f)
                lineTo(317f, 231f)
                lineTo(213f, 291f)
                lineTo(480f, 446f)
                close()
            }
        }.build()
        return _Package2!!
    }

@Suppress("ObjectPropertyName")
private var _Package2: ImageVector? = null
