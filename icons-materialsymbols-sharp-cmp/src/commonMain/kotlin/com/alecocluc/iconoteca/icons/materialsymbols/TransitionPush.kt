package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TransitionPush: ImageVector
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
                lineTo(480f, 160f)
                lineTo(480f, 800f)
                lineTo(338f, 800f)
                close()
                moveTo(560f, 800f)
                lineTo(560f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(560f, 800f)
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
