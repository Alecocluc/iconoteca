package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ActivityZone: ImageVector
    get() {
        if (_ActivityZone != null) {
            return _ActivityZone!!
        }
        _ActivityZone = ImageVector.Builder(
            name = "ActivityZone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 880f)
                quadTo(150f, 880f, 115f, 845f)
                quadTo(80f, 810f, 80f, 760f)
                quadTo(80f, 718f, 105.5f, 686f)
                quadTo(131f, 654f, 170f, 644f)
                lineTo(170f, 316f)
                quadTo(131f, 306f, 105.5f, 274f)
                quadTo(80f, 242f, 80f, 200f)
                quadTo(80f, 150f, 115f, 115f)
                quadTo(150f, 80f, 200f, 80f)
                quadTo(242f, 80f, 274f, 105.5f)
                quadTo(306f, 131f, 316f, 170f)
                lineTo(644f, 170f)
                quadTo(654f, 131f, 686f, 105.5f)
                quadTo(718f, 80f, 760f, 80f)
                quadTo(810f, 80f, 845f, 115f)
                quadTo(880f, 150f, 880f, 200f)
                quadTo(880f, 242f, 854.5f, 274f)
                quadTo(829f, 306f, 790f, 316f)
                lineTo(790f, 644f)
                quadTo(829f, 654f, 854.5f, 686f)
                quadTo(880f, 718f, 880f, 760f)
                quadTo(880f, 810f, 845f, 845f)
                quadTo(810f, 880f, 760f, 880f)
                quadTo(718f, 880f, 686f, 854.5f)
                quadTo(654f, 829f, 644f, 790f)
                lineTo(316f, 790f)
                quadTo(306f, 829f, 274f, 854.5f)
                quadTo(242f, 880f, 200f, 880f)
                close()
                moveTo(316f, 730f)
                lineTo(644f, 730f)
                quadTo(652f, 698f, 675f, 675f)
                quadTo(698f, 652f, 730f, 644f)
                lineTo(730f, 316f)
                quadTo(698f, 308f, 675f, 285f)
                quadTo(652f, 262f, 644f, 230f)
                lineTo(316f, 230f)
                quadTo(308f, 262f, 285f, 285f)
                quadTo(262f, 308f, 230f, 316f)
                lineTo(230f, 644f)
                quadTo(262f, 652f, 285f, 675f)
                quadTo(308f, 698f, 316f, 730f)
                close()
            }
        }.build()
        return _ActivityZone!!
    }

@Suppress("ObjectPropertyName")
private var _ActivityZone: ImageVector? = null
