package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Bolt: ImageVector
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
                moveTo(360f, 600f)
                lineTo(217f, 600f)
                quadTo(199f, 600f, 190.5f, 584f)
                quadTo(182f, 568f, 193f, 553f)
                lineTo(531f, 65f)
                quadTo(539f, 54f, 551f, 50f)
                quadTo(563f, 46f, 575f, 51f)
                quadTo(587f, 56f, 594f, 67f)
                quadTo(601f, 78f, 599f, 91f)
                lineTo(560f, 400f)
                lineTo(736f, 400f)
                quadTo(755f, 400f, 763f, 417f)
                quadTo(771f, 434f, 759f, 449f)
                lineTo(388f, 894f)
                quadTo(380f, 904f, 367.5f, 907f)
                quadTo(355f, 910f, 344f, 905f)
                quadTo(333f, 900f, 326.5f, 889f)
                quadTo(320f, 878f, 322f, 865f)
                lineTo(360f, 600f)
                close()
                moveTo(473f, 485f)
                close()
            }
        }.build()
        return _Bolt!!
    }

@Suppress("ObjectPropertyName")
private var _Bolt: ImageVector? = null
