package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GameStickLeft: ImageVector
    get() {
        if (_GameStickLeft != null) {
            return _GameStickLeft!!
        }
        _GameStickLeft = ImageVector.Builder(
            name = "GameStickLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(674f, 604f)
                lineTo(674f, 800f)
                lineTo(285f, 800f)
                lineTo(285f, 604f)
                quadTo(193f, 573f, 136.5f, 518.49f)
                quadTo(80f, 463.98f, 80f, 397.2f)
                quadTo(80f, 298f, 196.5f, 229f)
                quadTo(313f, 160f, 480f, 160f)
                quadTo(647f, 160f, 763.5f, 229.25f)
                quadTo(880f, 298.49f, 880f, 397f)
                quadTo(880f, 464.24f, 823.5f, 519.12f)
                quadTo(767f, 574f, 674f, 604f)
                close()
                moveTo(432f, 500f)
                lineTo(548f, 500f)
                lineTo(548f, 470f)
                lineTo(462f, 470f)
                lineTo(462f, 295f)
                lineTo(432f, 295f)
                lineTo(432f, 500f)
                close()
            }
        }.build()
        return _GameStickLeft!!
    }

@Suppress("ObjectPropertyName")
private var _GameStickLeft: ImageVector? = null
