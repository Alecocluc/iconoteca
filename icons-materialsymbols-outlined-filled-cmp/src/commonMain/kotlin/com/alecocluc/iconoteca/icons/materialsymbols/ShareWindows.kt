package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShareWindows: ImageVector
    get() {
        if (_ShareWindows != null) {
            return _ShareWindows!!
        }
        _ShareWindows = ImageVector.Builder(
            name = "ShareWindows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 590f)
                lineTo(300f, 350f)
                quadTo(300f, 325f, 317.63f, 307.5f)
                quadTo(335.25f, 290f, 360f, 290f)
                lineTo(710f, 290f)
                lineTo(597f, 177f)
                lineTo(640f, 135f)
                lineTo(825f, 320f)
                lineTo(640f, 506f)
                lineTo(597f, 464f)
                lineTo(710f, 350f)
                lineTo(360f, 350f)
                lineTo(360f, 590f)
                lineTo(300f, 590f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 590f)
                lineTo(760f, 590f)
                lineTo(760f, 780f)
                quadTo(760f, 804.75f, 742.38f, 822.37f)
                quadTo(724.75f, 840f, 700f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _ShareWindows!!
    }

@Suppress("ObjectPropertyName")
private var _ShareWindows: ImageVector? = null
