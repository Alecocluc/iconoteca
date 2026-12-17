package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DetectorStatus: ImageVector
    get() {
        if (_DetectorStatus != null) {
            return _DetectorStatus!!
        }
        _DetectorStatus = ImageVector.Builder(
            name = "DetectorStatus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 755f)
                lineTo(586f, 607f)
                quadTo(595.07f, 597.77f, 607.53f, 597.38f)
                quadTo(620f, 597f, 629f, 606.05f)
                quadTo(638f, 615.11f, 638f, 627.55f)
                quadTo(638f, 640f, 629f, 649f)
                lineTo(459f, 819f)
                quadTo(450f, 828f, 438f, 828f)
                quadTo(426f, 828f, 417f, 819f)
                lineTo(331f, 733f)
                quadTo(322f, 724f, 322.5f, 712f)
                quadTo(323f, 700f, 332f, 690.61f)
                quadTo(341f, 682f, 353f, 682f)
                quadTo(365f, 682f, 374f, 691f)
                lineTo(438f, 755f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(780f, 240f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(301f, 300f)
                lineTo(319f, 360f)
                lineTo(641f, 360f)
                lineTo(659f, 300f)
                lineTo(301f, 300f)
                close()
                moveTo(319f, 420f)
                quadTo(299.5f, 420f, 283.75f, 408.37f)
                quadTo(268f, 396.75f, 262f, 378f)
                lineTo(237f, 300f)
                lineTo(180f, 300f)
                quadTo(155.25f, 300f, 137.63f, 282.37f)
                quadTo(120f, 264.75f, 120f, 240f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 240f)
                quadTo(840f, 264.75f, 822.38f, 282.37f)
                quadTo(804.75f, 300f, 780f, 300f)
                lineTo(723f, 300f)
                lineTo(693f, 381f)
                quadTo(686.07f, 398.25f, 670.66f, 409.12f)
                quadTo(655.26f, 420f, 636f, 420f)
                lineTo(319f, 420f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _DetectorStatus!!
    }

@Suppress("ObjectPropertyName")
private var _DetectorStatus: ImageVector? = null
