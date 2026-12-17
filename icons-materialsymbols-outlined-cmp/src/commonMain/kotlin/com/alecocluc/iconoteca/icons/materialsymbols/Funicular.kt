package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Funicular: ImageVector
    get() {
        if (_Funicular != null) {
            return _Funicular!!
        }
        _Funicular = ImageVector.Builder(
            name = "Funicular",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 920f)
                lineTo(40f, 856f)
                lineTo(244f, 800f)
                lineTo(244f, 673f)
                lineTo(120f, 673f)
                lineTo(120f, 220f)
                lineTo(80f, 220f)
                lineTo(80f, 160f)
                lineTo(202f, 160f)
                lineTo(202f, 80f)
                lineTo(757f, 80f)
                lineTo(757f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 220f)
                lineTo(840f, 220f)
                lineTo(840f, 591f)
                lineTo(715f, 591f)
                lineTo(715f, 671f)
                lineTo(920f, 615f)
                lineTo(920f, 678f)
                lineTo(40f, 920f)
                close()
                moveTo(344f, 773f)
                lineTo(615f, 699f)
                lineTo(615f, 591f)
                lineTo(510f, 591f)
                lineTo(510f, 673f)
                lineTo(344f, 673f)
                lineTo(344f, 773f)
                close()
                moveTo(180f, 613f)
                lineTo(450f, 613f)
                lineTo(450f, 553f)
                lineTo(180f, 553f)
                lineTo(180f, 613f)
                close()
                moveTo(510f, 531f)
                lineTo(780f, 531f)
                lineTo(780f, 471f)
                lineTo(510f, 471f)
                lineTo(510f, 531f)
                close()
                moveTo(180f, 493f)
                lineTo(450f, 493f)
                lineTo(450f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 493f)
                close()
                moveTo(510f, 411f)
                lineTo(780f, 411f)
                lineTo(780f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 411f)
                close()
                moveTo(450f, 613f)
                lineTo(450f, 553f)
                lineTo(450f, 613f)
                close()
                moveTo(510f, 531f)
                lineTo(510f, 471f)
                lineTo(510f, 531f)
                close()
            }
        }.build()
        return _Funicular!!
    }

@Suppress("ObjectPropertyName")
private var _Funicular: ImageVector? = null
