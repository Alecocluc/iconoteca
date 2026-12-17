package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DeviceHub: ImageVector
    get() {
        if (_DeviceHub != null) {
            return _DeviceHub!!
        }
        _DeviceHub = ImageVector.Builder(
            name = "DeviceHub",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 660f)
                lineTo(274f, 660f)
                lineTo(450f, 484f)
                lineTo(450f, 335f)
                quadTo(415f, 323f, 392.5f, 294.35f)
                quadTo(370f, 265.7f, 370f, 230f)
                quadTo(370f, 184.17f, 402.12f, 152.08f)
                quadTo(434.24f, 120f, 480.12f, 120f)
                quadTo(526f, 120f, 558f, 152.08f)
                quadTo(590f, 184.17f, 590f, 230f)
                quadTo(590f, 265.7f, 567.5f, 294.35f)
                quadTo(545f, 323f, 510f, 335f)
                lineTo(510f, 484f)
                lineTo(686f, 660f)
                lineTo(840f, 660f)
                lineTo(840f, 840f)
                lineTo(660f, 840f)
                lineTo(660f, 724f)
                lineTo(480f, 544f)
                lineTo(300f, 724f)
                lineTo(300f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _DeviceHub!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceHub: ImageVector? = null
