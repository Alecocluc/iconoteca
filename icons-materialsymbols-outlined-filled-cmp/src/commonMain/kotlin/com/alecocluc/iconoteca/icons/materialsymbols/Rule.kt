package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Rule: ImageVector
    get() {
        if (_Rule != null) {
            return _Rule!!
        }
        _Rule = ImageVector.Builder(
            name = "Rule",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(576f, 800f)
                lineTo(534f, 758f)
                lineTo(645f, 647f)
                lineTo(534f, 536f)
                lineTo(576f, 494f)
                lineTo(687f, 605f)
                lineTo(798f, 494f)
                lineTo(840f, 536f)
                lineTo(729f, 647f)
                lineTo(840f, 758f)
                lineTo(798f, 800f)
                lineTo(687f, 689f)
                lineTo(576f, 800f)
                close()
                moveTo(659f, 426f)
                lineTo(517f, 284f)
                lineTo(559f, 242f)
                lineTo(659f, 341f)
                lineTo(838f, 162f)
                lineTo(880f, 205f)
                lineTo(659f, 426f)
                close()
                moveTo(80f, 670f)
                lineTo(80f, 610f)
                lineTo(440f, 610f)
                lineTo(440f, 670f)
                lineTo(80f, 670f)
                close()
                moveTo(80f, 350f)
                lineTo(80f, 290f)
                lineTo(440f, 290f)
                lineTo(440f, 350f)
                lineTo(80f, 350f)
                close()
            }
        }.build()
        return _Rule!!
    }

@Suppress("ObjectPropertyName")
private var _Rule: ImageVector? = null
