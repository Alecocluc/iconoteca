package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoonStars: ImageVector
    get() {
        if (_MoonStars != null) {
            return _MoonStars!!
        }
        _MoonStars = ImageVector.Builder(
            name = "MoonStars",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(614f, 292f)
                lineTo(508f, 186f)
                lineTo(614f, 80f)
                lineTo(720f, 186f)
                lineTo(614f, 292f)
                close()
                moveTo(814f, 412f)
                lineTo(748f, 346f)
                lineTo(814f, 280f)
                lineTo(880f, 346f)
                lineTo(814f, 412f)
                close()
                moveTo(483f, 880f)
                quadTo(399f, 880f, 325.5f, 848f)
                quadTo(252f, 816f, 197.5f, 761.5f)
                quadTo(143f, 707f, 111f, 633.5f)
                quadTo(79f, 560f, 79f, 476f)
                quadTo(79f, 330f, 172f, 218.5f)
                quadTo(265f, 107f, 409f, 80f)
                quadTo(391f, 178f, 420f, 272.5f)
                quadTo(449f, 367f, 520f, 438f)
                quadTo(591f, 509f, 685.5f, 538.5f)
                quadTo(780f, 568f, 879f, 550f)
                quadTo(853f, 694f, 741f, 787f)
                quadTo(629f, 880f, 483f, 880f)
                close()
            }
        }.build()
        return _MoonStars!!
    }

@Suppress("ObjectPropertyName")
private var _MoonStars: ImageVector? = null
