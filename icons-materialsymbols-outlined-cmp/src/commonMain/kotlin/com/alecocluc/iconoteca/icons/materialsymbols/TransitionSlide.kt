package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TransitionSlide: ImageVector
    get() {
        if (_TransitionSlide != null) {
            return _TransitionSlide!!
        }
        _TransitionSlide = ImageVector.Builder(
            name = "TransitionSlide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 800f)
                quadTo(76f, 800f, 58f, 782f)
                quadTo(40f, 764f, 40f, 740f)
                lineTo(40f, 220f)
                quadTo(40f, 196f, 58f, 178f)
                quadTo(76f, 160f, 100f, 160f)
                lineTo(220f, 160f)
                quadTo(244f, 160f, 262f, 178f)
                quadTo(280f, 196f, 280f, 220f)
                lineTo(280f, 740f)
                quadTo(280f, 764f, 262f, 782f)
                quadTo(244f, 800f, 220f, 800f)
                lineTo(100f, 800f)
                close()
                moveTo(100f, 741f)
                lineTo(220f, 741f)
                lineTo(220f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 741f)
                close()
                moveTo(420f, 800f)
                quadTo(396f, 800f, 378f, 782f)
                quadTo(360f, 764f, 360f, 740f)
                lineTo(360f, 220f)
                quadTo(360f, 196f, 378f, 178f)
                quadTo(396f, 160f, 420f, 160f)
                lineTo(860f, 160f)
                quadTo(884f, 160f, 902f, 178f)
                quadTo(920f, 196f, 920f, 220f)
                lineTo(920f, 740f)
                quadTo(920f, 764f, 902f, 782f)
                quadTo(884f, 800f, 860f, 800f)
                lineTo(420f, 800f)
                close()
                moveTo(420f, 741f)
                lineTo(860f, 741f)
                lineTo(860f, 220f)
                lineTo(420f, 220f)
                lineTo(420f, 741f)
                close()
                moveTo(220f, 741f)
                lineTo(220f, 220f)
                lineTo(220f, 741f)
                close()
                moveTo(420f, 741f)
                lineTo(420f, 220f)
                lineTo(420f, 741f)
                close()
            }
        }.build()
        return _TransitionSlide!!
    }

@Suppress("ObjectPropertyName")
private var _TransitionSlide: ImageVector? = null
