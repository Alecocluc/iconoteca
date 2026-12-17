package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Enterprise: ImageVector
    get() {
        if (_Enterprise != null) {
            return _Enterprise!!
        }
        _Enterprise = ImageVector.Builder(
            name = "Enterprise",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(533f, 592.96f)
                quadTo(555f, 570.91f, 555f, 539.96f)
                quadTo(555f, 509f, 532.96f, 487f)
                quadTo(510.91f, 465f, 479.96f, 465f)
                quadTo(449f, 465f, 427f, 487.04f)
                quadTo(405f, 509.09f, 405f, 540.04f)
                quadTo(405f, 571f, 427.04f, 593f)
                quadTo(449.09f, 615f, 480.04f, 615f)
                quadTo(511f, 615f, 533f, 592.96f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
            }
        }.build()
        return _Enterprise!!
    }

@Suppress("ObjectPropertyName")
private var _Enterprise: ImageVector? = null
