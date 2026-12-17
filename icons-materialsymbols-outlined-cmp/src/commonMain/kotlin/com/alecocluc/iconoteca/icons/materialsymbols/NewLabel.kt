package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NewLabel: ImageVector
    get() {
        if (_NewLabel != null) {
            return _NewLabel!!
        }
        _NewLabel = ImageVector.Builder(
            name = "NewLabel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 800f)
                lineTo(440f, 740f)
                lineTo(611f, 740f)
                lineTo(806f, 480f)
                lineTo(611f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 480f)
                lineTo(80f, 480f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(611f, 160f)
                quadTo(625.25f, 160f, 638f, 166.37f)
                quadTo(650.75f, 172.75f, 659f, 184f)
                lineTo(881f, 480f)
                lineTo(660f, 776f)
                quadTo(651.75f, 787.25f, 639f, 793.62f)
                quadTo(626.25f, 800f, 612f, 800f)
                lineTo(440f, 800f)
                close()
                moveTo(473f, 480f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 660f)
                lineTo(200f, 660f)
                lineTo(200f, 540f)
                lineTo(260f, 540f)
                lineTo(260f, 660f)
                lineTo(380f, 660f)
                lineTo(380f, 720f)
                lineTo(260f, 720f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
                close()
            }
        }.build()
        return _NewLabel!!
    }

@Suppress("ObjectPropertyName")
private var _NewLabel: ImageVector? = null
