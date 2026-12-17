package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ToysFan: ImageVector
    get() {
        if (_ToysFan != null) {
            return _ToysFan!!
        }
        _ToysFan = ImageVector.Builder(
            name = "ToysFan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                quadTo(480f, 389f, 544.5f, 324.5f)
                quadTo(609f, 260f, 700f, 260f)
                quadTo(791f, 260f, 855.5f, 324.5f)
                quadTo(920f, 389f, 920f, 480f)
                lineTo(480f, 480f)
                close()
                moveTo(104.5f, 635.5f)
                quadTo(40f, 571f, 40f, 480f)
                lineTo(480f, 480f)
                quadTo(480f, 571f, 415.5f, 635.5f)
                quadTo(351f, 700f, 260f, 700f)
                quadTo(169f, 700f, 104.5f, 635.5f)
                close()
                moveTo(480f, 480f)
                quadTo(389f, 480f, 324.5f, 415.5f)
                quadTo(260f, 351f, 260f, 260f)
                quadTo(260f, 169f, 324.5f, 104.5f)
                quadTo(389f, 40f, 480f, 40f)
                lineTo(480f, 480f)
                close()
                moveTo(480f, 920f)
                lineTo(480f, 480f)
                quadTo(571f, 480f, 635.5f, 544.5f)
                quadTo(700f, 609f, 700f, 700f)
                quadTo(700f, 791f, 635.5f, 855.5f)
                quadTo(571f, 920f, 480f, 920f)
                close()
            }
        }.build()
        return _ToysFan!!
    }

@Suppress("ObjectPropertyName")
private var _ToysFan: ImageVector? = null
