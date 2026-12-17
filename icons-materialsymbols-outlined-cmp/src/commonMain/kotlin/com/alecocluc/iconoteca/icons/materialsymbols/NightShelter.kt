package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NightShelter: ImageVector
    get() {
        if (_NightShelter != null) {
            return _NightShelter!!
        }
        _NightShelter = ImageVector.Builder(
            name = "NightShelter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 720f)
                lineTo(320f, 720f)
                lineTo(320f, 660f)
                lineTo(640f, 660f)
                lineTo(640f, 720f)
                lineTo(680f, 720f)
                lineTo(680f, 560f)
                quadTo(680f, 527f, 656.5f, 503.5f)
                quadTo(633f, 480f, 600f, 480f)
                lineTo(460f, 480f)
                lineTo(460f, 620f)
                lineTo(320f, 620f)
                lineTo(320f, 440f)
                lineTo(280f, 440f)
                lineTo(280f, 720f)
                close()
                moveTo(425.5f, 585.5f)
                quadTo(440f, 571f, 440f, 550f)
                quadTo(440f, 529f, 425.5f, 514.5f)
                quadTo(411f, 500f, 390f, 500f)
                quadTo(369f, 500f, 354.5f, 514.5f)
                quadTo(340f, 529f, 340f, 550f)
                quadTo(340f, 571f, 354.5f, 585.5f)
                quadTo(369f, 600f, 390f, 600f)
                quadTo(411f, 600f, 425.5f, 585.5f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _NightShelter!!
    }

@Suppress("ObjectPropertyName")
private var _NightShelter: ImageVector? = null
