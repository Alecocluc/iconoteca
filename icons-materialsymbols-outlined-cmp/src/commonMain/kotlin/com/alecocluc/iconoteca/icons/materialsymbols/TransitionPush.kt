package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TransitionPush: ImageVector
    get() {
        if (_TransitionPush != null) {
            return _TransitionPush!!
        }
        _TransitionPush = ImageVector.Builder(
            name = "TransitionPush",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(338f, 800f)
                lineTo(338f, 741f)
                lineTo(420f, 741f)
                lineTo(420f, 220f)
                lineTo(338f, 220f)
                lineTo(338f, 160f)
                lineTo(420f, 160f)
                quadTo(444f, 160f, 462f, 178f)
                quadTo(480f, 196f, 480f, 220f)
                lineTo(480f, 740f)
                quadTo(480f, 764f, 462f, 782f)
                quadTo(444f, 800f, 420f, 800f)
                lineTo(338f, 800f)
                close()
                moveTo(620f, 800f)
                quadTo(596f, 800f, 578f, 782f)
                quadTo(560f, 764f, 560f, 740f)
                lineTo(560f, 220f)
                quadTo(560f, 196f, 578f, 178f)
                quadTo(596f, 160f, 620f, 160f)
                lineTo(860f, 160f)
                quadTo(884f, 160f, 902f, 178f)
                quadTo(920f, 196f, 920f, 220f)
                lineTo(920f, 740f)
                quadTo(920f, 764f, 902f, 782f)
                quadTo(884f, 800f, 860f, 800f)
                lineTo(620f, 800f)
                close()
                moveTo(620f, 741f)
                lineTo(860f, 741f)
                lineTo(860f, 220f)
                lineTo(620f, 220f)
                lineTo(620f, 741f)
                close()
                moveTo(212f, 630f)
                lineTo(169f, 588f)
                lineTo(245f, 510f)
                lineTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(245f, 450f)
                lineTo(169f, 374f)
                lineTo(211f, 332f)
                lineTo(360f, 480f)
                lineTo(212f, 630f)
                close()
                moveTo(620f, 741f)
                lineTo(620f, 220f)
                lineTo(620f, 741f)
                close()
            }
        }.build()
        return _TransitionPush!!
    }

@Suppress("ObjectPropertyName")
private var _TransitionPush: ImageVector? = null
