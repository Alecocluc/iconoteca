package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GameStickL3: ImageVector
    get() {
        if (_GameStickL3 != null) {
            return _GameStickL3!!
        }
        _GameStickL3 = ImageVector.Builder(
            name = "GameStickL3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 174f)
                lineTo(380f, 41f)
                lineTo(580f, 41f)
                lineTo(480f, 174f)
                close()
                moveTo(674f, 684f)
                lineTo(674f, 880f)
                lineTo(285f, 880f)
                lineTo(285f, 684f)
                quadTo(193f, 653f, 136.5f, 598.5f)
                quadTo(80f, 544f, 80f, 477f)
                quadTo(80f, 378f, 196.5f, 309f)
                quadTo(313f, 240f, 480f, 240f)
                quadTo(647f, 240f, 763.5f, 309f)
                quadTo(880f, 378f, 880f, 477f)
                quadTo(880f, 544f, 823.5f, 599f)
                quadTo(767f, 654f, 674f, 684f)
                close()
                moveTo(432f, 580f)
                lineTo(548f, 580f)
                lineTo(548f, 550f)
                lineTo(462f, 550f)
                lineTo(462f, 375f)
                lineTo(432f, 375f)
                lineTo(432f, 580f)
                close()
            }
        }.build()
        return _GameStickL3!!
    }

@Suppress("ObjectPropertyName")
private var _GameStickL3: ImageVector? = null
