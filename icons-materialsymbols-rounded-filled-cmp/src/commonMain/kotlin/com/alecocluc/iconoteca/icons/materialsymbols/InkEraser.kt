package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InkEraser: ImageVector
    get() {
        if (_InkEraser != null) {
            return _InkEraser!!
        }
        _InkEraser = ImageVector.Builder(
            name = "InkEraser",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(678f, 740f)
                lineTo(851f, 740f)
                quadTo(864f, 740f, 872.5f, 748.5f)
                quadTo(881f, 757f, 881f, 770f)
                quadTo(881f, 783f, 872.5f, 791.5f)
                quadTo(864f, 800f, 851f, 800f)
                lineTo(618f, 800f)
                lineTo(678f, 740f)
                close()
                moveTo(192f, 800f)
                quadTo(186f, 800f, 180.5f, 798f)
                quadTo(175f, 796f, 170f, 791f)
                lineTo(98f, 716f)
                quadTo(80f, 699f, 80.5f, 674.5f)
                quadTo(81f, 650f, 97f, 633f)
                lineTo(555f, 135f)
                quadTo(571f, 118f, 595.5f, 118f)
                quadTo(620f, 118f, 637f, 135f)
                lineTo(842f, 350f)
                quadTo(859f, 367f, 860f, 392f)
                quadTo(861f, 417f, 844f, 434f)
                lineTo(512f, 790f)
                quadTo(507f, 795f, 501.5f, 797.5f)
                quadTo(496f, 800f, 490f, 800f)
                lineTo(192f, 800f)
                close()
            }
        }.build()
        return _InkEraser!!
    }

@Suppress("ObjectPropertyName")
private var _InkEraser: ImageVector? = null
