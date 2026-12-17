package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OpenInNew: ImageVector
    get() {
        if (_OpenInNew != null) {
            return _OpenInNew!!
        }
        _OpenInNew = ImageVector.Builder(
            name = "OpenInNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(429f, 120f)
                quadTo(441.75f, 120f, 450.38f, 128.68f)
                quadTo(459f, 137.35f, 459f, 150.18f)
                quadTo(459f, 163f, 450.38f, 171.5f)
                quadTo(441.75f, 180f, 429f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 531f)
                quadTo(780f, 518.25f, 788.68f, 509.62f)
                quadTo(797.35f, 501f, 810.18f, 501f)
                quadTo(823f, 501f, 831.5f, 509.62f)
                quadTo(840f, 518.25f, 840f, 531f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(780f, 223f)
                lineTo(403f, 600f)
                quadTo(394f, 609f, 382f, 608.5f)
                quadTo(370f, 608f, 361f, 599f)
                quadTo(352f, 590f, 352f, 578f)
                quadTo(352f, 566f, 361f, 557f)
                lineTo(738f, 180f)
                lineTo(549f, 180f)
                quadTo(536.25f, 180f, 527.63f, 171.32f)
                quadTo(519f, 162.65f, 519f, 149.82f)
                quadTo(519f, 137f, 527.63f, 128.5f)
                quadTo(536.25f, 120f, 549f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 411f)
                quadTo(840f, 423.75f, 831.32f, 432.37f)
                quadTo(822.65f, 441f, 809.82f, 441f)
                quadTo(797f, 441f, 788.5f, 432.37f)
                quadTo(780f, 423.75f, 780f, 411f)
                lineTo(780f, 223f)
                close()
            }
        }.build()
        return _OpenInNew!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNew: ImageVector? = null
