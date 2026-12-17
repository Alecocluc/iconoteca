package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SplitscreenVerticalAdd: ImageVector
    get() {
        if (_SplitscreenVerticalAdd != null) {
            return _SplitscreenVerticalAdd!!
        }
        _SplitscreenVerticalAdd = ImageVector.Builder(
            name = "SplitscreenVerticalAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(427f, 120f)
                lineTo(427f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(532f, 840f)
                lineTo(532f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 624f)
                quadTo(830f, 622f, 820f, 621f)
                quadTo(810f, 620f, 800f, 620f)
                quadTo(725.3f, 620f, 672.65f, 672.48f)
                quadTo(620f, 724.95f, 620f, 800.05f)
                quadTo(620f, 810f, 621f, 820f)
                quadTo(622f, 830f, 624f, 840f)
                lineTo(532f, 840f)
                close()
                moveTo(780f, 920f)
                lineTo(780f, 840f)
                lineTo(700f, 840f)
                lineTo(700f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 920f)
                lineTo(780f, 920f)
                close()
            }
        }.build()
        return _SplitscreenVerticalAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenVerticalAdd: ImageVector? = null
