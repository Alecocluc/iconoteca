package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Label: ImageVector
    get() {
        if (_Label != null) {
            return _Label!!
        }
        _Label = ImageVector.Builder(
            name = "Label",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(611f, 160f)
                quadTo(625.25f, 160f, 638f, 166.37f)
                quadTo(650.75f, 172.75f, 659f, 184f)
                lineTo(854f, 444f)
                quadTo(866f, 459.68f, 866f, 479.84f)
                quadTo(866f, 500f, 854f, 516f)
                lineTo(660f, 776f)
                quadTo(651.75f, 787.25f, 639f, 793.62f)
                quadTo(626.25f, 800f, 612f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(611f, 740f)
                lineTo(806f, 480f)
                lineTo(611f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(473f, 480f)
                close()
            }
        }.build()
        return _Label!!
    }

@Suppress("ObjectPropertyName")
private var _Label: ImageVector? = null
