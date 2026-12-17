package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HomeMini: ImageVector
    get() {
        if (_HomeMini != null) {
            return _HomeMini!!
        }
        _HomeMini = ImageVector.Builder(
            name = "HomeMini",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(628f, 218.5f)
                quadTo(700f, 237f, 756f, 272.5f)
                quadTo(812f, 308f, 846f, 360f)
                quadTo(880f, 412f, 880f, 480f)
                lineTo(80f, 480f)
                quadTo(80f, 412f, 114f, 360f)
                quadTo(148f, 308f, 204f, 272.5f)
                quadTo(260f, 237f, 332f, 218.5f)
                quadTo(404f, 200f, 480f, 200f)
                quadTo(556f, 200f, 628f, 218.5f)
                close()
                moveTo(350f, 760f)
                quadTo(253f, 760f, 180f, 697.5f)
                quadTo(107f, 635f, 87f, 540f)
                lineTo(873f, 540f)
                quadTo(851f, 637f, 775f, 698.5f)
                quadTo(699f, 760f, 600f, 760f)
                lineTo(350f, 760f)
                close()
            }
        }.build()
        return _HomeMini!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMini: ImageVector? = null
