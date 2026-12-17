package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Package2: ImageVector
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
                moveTo(480f, 892f)
                lineTo(120f, 685f)
                lineTo(120f, 275f)
                lineTo(480f, 68f)
                lineTo(840f, 275f)
                lineTo(840f, 685f)
                lineTo(480f, 892f)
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
