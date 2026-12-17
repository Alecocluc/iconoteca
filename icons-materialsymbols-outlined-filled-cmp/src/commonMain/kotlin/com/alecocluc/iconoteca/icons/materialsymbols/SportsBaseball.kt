package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsBaseball: ImageVector
    get() {
        if (_SportsBaseball != null) {
            return _SportsBaseball!!
        }
        _SportsBaseball = ImageVector.Builder(
            name = "SportsBaseball",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171f, 737f)
                quadTo(126f, 681f, 103f, 615f)
                quadTo(80f, 549f, 80f, 480f)
                quadTo(80f, 410f, 103f, 344f)
                quadTo(126f, 278f, 171f, 222f)
                quadTo(232f, 268f, 266f, 336f)
                quadTo(300f, 404f, 300f, 480f)
                quadTo(300f, 555f, 266f, 623f)
                quadTo(232f, 691f, 171f, 737f)
                close()
                moveTo(339f, 855.5f)
                quadTo(270f, 831f, 216f, 781f)
                quadTo(285f, 725f, 323f, 646.5f)
                quadTo(361f, 568f, 361f, 480f)
                quadTo(361f, 392f, 323f, 313f)
                quadTo(285f, 234f, 216f, 179f)
                quadTo(270f, 129f, 339f, 104.5f)
                quadTo(408f, 80f, 480f, 80f)
                quadTo(552f, 80f, 621f, 104.5f)
                quadTo(690f, 129f, 744f, 179f)
                quadTo(675f, 234f, 637f, 313f)
                quadTo(599f, 392f, 599f, 480f)
                quadTo(599f, 568f, 637f, 646.5f)
                quadTo(675f, 725f, 744f, 781f)
                quadTo(690f, 831f, 621f, 855.5f)
                quadTo(552f, 880f, 480f, 880f)
                quadTo(408f, 880f, 339f, 855.5f)
                close()
                moveTo(789f, 737f)
                quadTo(728f, 691f, 694.5f, 623f)
                quadTo(661f, 555f, 661f, 480f)
                quadTo(661f, 404f, 694.5f, 336f)
                quadTo(728f, 268f, 789f, 222f)
                quadTo(834f, 278f, 857f, 344f)
                quadTo(880f, 410f, 880f, 480f)
                quadTo(880f, 549f, 857f, 615f)
                quadTo(834f, 681f, 789f, 737f)
                close()
            }
        }.build()
        return _SportsBaseball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsBaseball: ImageVector? = null
