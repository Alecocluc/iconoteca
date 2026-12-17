package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Bolt: ImageVector
    get() {
        if (_Bolt != null) {
            return _Bolt!!
        }
        _Bolt = ImageVector.Builder(
            name = "Bolt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(393f, 795f)
                lineTo(672f, 460f)
                lineTo(492f, 460f)
                lineTo(528f, 174f)
                lineTo(275f, 540f)
                lineTo(429f, 540f)
                lineTo(393f, 795f)
                close()
                moveTo(320f, 880f)
                lineTo(360f, 600f)
                lineTo(160f, 600f)
                lineTo(520f, 80f)
                lineTo(600f, 80f)
                lineTo(560f, 400f)
                lineTo(800f, 400f)
                lineTo(400f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(474f, 484f)
                close()
            }
        }.build()
        return _Bolt!!
    }

@Suppress("ObjectPropertyName")
private var _Bolt: ImageVector? = null
