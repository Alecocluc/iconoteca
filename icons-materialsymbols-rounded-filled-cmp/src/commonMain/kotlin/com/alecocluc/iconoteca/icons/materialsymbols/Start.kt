package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Start: ImageVector
    get() {
        if (_Start != null) {
            return _Start!!
        }
        _Start = ImageVector.Builder(
            name = "Start",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 720f)
                quadTo(97f, 720f, 88.5f, 711.5f)
                quadTo(80f, 703f, 80f, 690f)
                lineTo(80f, 270f)
                quadTo(80f, 257f, 88.5f, 248.5f)
                quadTo(97f, 240f, 110f, 240f)
                quadTo(123f, 240f, 131.5f, 248.5f)
                quadTo(140f, 257f, 140f, 270f)
                lineTo(140f, 690f)
                quadTo(140f, 703f, 131.5f, 711.5f)
                quadTo(123f, 720f, 110f, 720f)
                close()
                moveTo(765f, 510f)
                lineTo(269f, 510f)
                quadTo(256f, 510f, 247.5f, 501.5f)
                quadTo(239f, 493f, 239f, 480f)
                quadTo(239f, 467f, 247.5f, 458.5f)
                quadTo(256f, 450f, 269f, 450f)
                lineTo(765f, 450f)
                lineTo(618f, 302f)
                quadTo(609f, 293f, 609f, 281f)
                quadTo(609f, 269f, 618f, 260f)
                quadTo(627f, 251f, 639f, 251f)
                quadTo(651f, 251f, 660f, 260f)
                lineTo(859f, 459f)
                quadTo(864f, 464f, 866f, 469f)
                quadTo(868f, 474f, 868f, 480f)
                quadTo(868f, 486f, 866f, 491f)
                quadTo(864f, 496f, 859f, 501f)
                lineTo(660f, 700f)
                quadTo(651f, 709f, 639f, 709f)
                quadTo(627f, 709f, 618f, 700f)
                quadTo(609f, 691f, 609f, 678.5f)
                quadTo(609f, 666f, 618f, 657f)
                lineTo(765f, 510f)
                close()
            }
        }.build()
        return _Start!!
    }

@Suppress("ObjectPropertyName")
private var _Start: ImageVector? = null
