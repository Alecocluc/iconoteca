package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Commit: ImageVector
    get() {
        if (_Commit != null) {
            return _Commit!!
        }
        _Commit = ImageVector.Builder(
            name = "Commit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352.5f, 634.5f)
                quadTo(298f, 589f, 284f, 520f)
                lineTo(120f, 520f)
                quadTo(103f, 520f, 91.5f, 508.5f)
                quadTo(80f, 497f, 80f, 480f)
                quadTo(80f, 463f, 91.5f, 451.5f)
                quadTo(103f, 440f, 120f, 440f)
                lineTo(284f, 440f)
                quadTo(298f, 371f, 352.5f, 325.5f)
                quadTo(407f, 280f, 480f, 280f)
                quadTo(553f, 280f, 607.5f, 325.5f)
                quadTo(662f, 371f, 676f, 440f)
                lineTo(840f, 440f)
                quadTo(857f, 440f, 868.5f, 451.5f)
                quadTo(880f, 463f, 880f, 480f)
                quadTo(880f, 497f, 868.5f, 508.5f)
                quadTo(857f, 520f, 840f, 520f)
                lineTo(676f, 520f)
                quadTo(662f, 589f, 607.5f, 634.5f)
                quadTo(553f, 680f, 480f, 680f)
                quadTo(407f, 680f, 352.5f, 634.5f)
                close()
                moveTo(479.76f, 620f)
                quadTo(538f, 620f, 579f, 579.24f)
                quadTo(620f, 538.47f, 620f, 480.24f)
                quadTo(620f, 422f, 579.24f, 381f)
                quadTo(538.47f, 340f, 480.24f, 340f)
                quadTo(422f, 340f, 381f, 380.76f)
                quadTo(340f, 421.53f, 340f, 479.76f)
                quadTo(340f, 538f, 380.76f, 579f)
                quadTo(421.53f, 620f, 479.76f, 620f)
                close()
            }
        }.build()
        return _Commit!!
    }

@Suppress("ObjectPropertyName")
private var _Commit: ImageVector? = null
