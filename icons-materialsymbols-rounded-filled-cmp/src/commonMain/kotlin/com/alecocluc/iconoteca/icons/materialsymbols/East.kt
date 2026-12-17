package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.East: ImageVector
    get() {
        if (_East != null) {
            return _East!!
        }
        _East = ImageVector.Builder(
            name = "East",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(766f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(766f, 450f)
                lineTo(579f, 263f)
                quadTo(570f, 254f, 570f, 242f)
                quadTo(570f, 230f, 579f, 221f)
                quadTo(588f, 212f, 600f, 212f)
                quadTo(612f, 212f, 621f, 221f)
                lineTo(859f, 459f)
                quadTo(864f, 464f, 866f, 469f)
                quadTo(868f, 474f, 868f, 480f)
                quadTo(868f, 486f, 866f, 491f)
                quadTo(864f, 496f, 859f, 501f)
                lineTo(621f, 739f)
                quadTo(612f, 748f, 600f, 748f)
                quadTo(588f, 748f, 579f, 739f)
                quadTo(570f, 730f, 570f, 718f)
                quadTo(570f, 706f, 579f, 697f)
                lineTo(766f, 510f)
                close()
            }
        }.build()
        return _East!!
    }

@Suppress("ObjectPropertyName")
private var _East: ImageVector? = null
