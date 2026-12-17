package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GppMaybe: ImageVector
    get() {
        if (_GppMaybe != null) {
            return _GppMaybe!!
        }
        _GppMaybe = ImageVector.Builder(
            name = "GppMaybe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504f, 616f)
                quadTo(514f, 606f, 514f, 592f)
                quadTo(514f, 578f, 504f, 568f)
                quadTo(494f, 558f, 480f, 558f)
                quadTo(466f, 558f, 456f, 568f)
                quadTo(446f, 578f, 446f, 592f)
                quadTo(446f, 606f, 456f, 616f)
                quadTo(466f, 626f, 480f, 626f)
                quadTo(494f, 626f, 504f, 616f)
                close()
                moveTo(450f, 492f)
                lineTo(510f, 492f)
                lineTo(510f, 285f)
                lineTo(450f, 285f)
                lineTo(450f, 492f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _GppMaybe!!
    }

@Suppress("ObjectPropertyName")
private var _GppMaybe: ImageVector? = null
