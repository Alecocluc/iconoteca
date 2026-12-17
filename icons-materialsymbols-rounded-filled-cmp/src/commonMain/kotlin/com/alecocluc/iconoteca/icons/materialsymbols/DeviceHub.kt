package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DeviceHub: ImageVector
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
                moveTo(120f, 810f)
                lineTo(120f, 690f)
                quadTo(120f, 677.25f, 128.63f, 668.62f)
                quadTo(137.25f, 660f, 150f, 660f)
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
                lineTo(810f, 660f)
                quadTo(822.75f, 660f, 831.38f, 668.62f)
                quadTo(840f, 677.25f, 840f, 690f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.38f, 831.37f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(690f, 840f)
                quadTo(677.25f, 840f, 668.63f, 831.37f)
                quadTo(660f, 822.75f, 660f, 810f)
                lineTo(660f, 724f)
                lineTo(480f, 544f)
                lineTo(300f, 724f)
                lineTo(300f, 810f)
                quadTo(300f, 822.75f, 291.38f, 831.37f)
                quadTo(282.75f, 840f, 270f, 840f)
                lineTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                close()
            }
        }.build()
        return _DeviceHub!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceHub: ImageVector? = null
