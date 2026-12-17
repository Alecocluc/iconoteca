package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TableBar: ImageVector
    get() {
        if (_TableBar != null) {
            return _TableBar!!
        }
        _TableBar = ImageVector.Builder(
            name = "TableBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 800f)
                lineTo(300f, 650f)
                quadTo(309f, 627f, 329f, 613.5f)
                quadTo(349f, 600f, 374f, 600f)
                lineTo(450f, 600f)
                lineTo(450f, 439f)
                quadTo(291f, 434f, 185.5f, 394f)
                quadTo(80f, 354f, 80f, 300f)
                quadTo(80f, 242f, 197f, 201f)
                quadTo(314f, 160f, 480f, 160f)
                quadTo(646f, 160f, 763f, 201f)
                quadTo(880f, 242f, 880f, 300f)
                quadTo(880f, 354f, 774.5f, 394f)
                quadTo(669f, 434f, 510f, 439f)
                lineTo(510f, 600f)
                lineTo(586f, 600f)
                quadTo(610f, 600f, 630.5f, 613.5f)
                quadTo(651f, 627f, 660f, 650f)
                lineTo(720f, 800f)
                lineTo(660f, 800f)
                lineTo(605f, 660f)
                lineTo(356f, 660f)
                lineTo(300f, 800f)
                lineTo(240f, 800f)
                close()
            }
        }.build()
        return _TableBar!!
    }

@Suppress("ObjectPropertyName")
private var _TableBar: ImageVector? = null
