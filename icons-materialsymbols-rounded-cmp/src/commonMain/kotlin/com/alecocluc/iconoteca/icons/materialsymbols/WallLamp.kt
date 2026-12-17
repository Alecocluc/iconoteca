package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WallLamp: ImageVector
    get() {
        if (_WallLamp != null) {
            return _WallLamp!!
        }
        _WallLamp = ImageVector.Builder(
            name = "WallLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128.5f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                lineTo(120f, 630f)
                quadTo(120f, 617.25f, 128.68f, 608.62f)
                quadTo(137.35f, 600f, 150.18f, 600f)
                quadTo(163f, 600f, 171.5f, 608.62f)
                quadTo(180f, 617.25f, 180f, 630f)
                lineTo(180f, 810f)
                quadTo(180f, 822.75f, 171.32f, 831.37f)
                quadTo(162.65f, 840f, 149.82f, 840f)
                quadTo(137f, 840f, 128.5f, 831.37f)
                close()
                moveTo(307f, 460f)
                lineTo(733f, 460f)
                lineTo(649f, 180f)
                lineTo(391f, 180f)
                lineTo(307f, 460f)
                close()
                moveTo(307f, 460f)
                lineTo(733f, 460f)
                lineTo(307f, 460f)
                close()
                moveTo(250f, 750f)
                quadTo(237.25f, 750f, 228.63f, 741.32f)
                quadTo(220f, 732.65f, 220f, 719.82f)
                quadTo(220f, 707f, 228.63f, 698.5f)
                quadTo(237.25f, 690f, 250f, 690f)
                lineTo(440f, 690f)
                quadTo(461.25f, 690f, 475.63f, 675.62f)
                quadTo(490f, 661.25f, 490f, 640f)
                lineTo(490f, 520f)
                lineTo(266f, 520f)
                quadTo(251f, 520f, 242f, 507.5f)
                quadTo(233f, 495f, 238f, 481f)
                lineTo(340f, 141f)
                quadTo(343f, 131f, 350.35f, 125.5f)
                quadTo(357.71f, 120f, 368f, 120f)
                lineTo(672f, 120f)
                quadTo(682.29f, 120f, 689.65f, 125.5f)
                quadTo(697f, 131f, 700f, 141f)
                lineTo(802f, 481f)
                quadTo(807f, 495f, 798f, 507.5f)
                quadTo(789f, 520f, 774f, 520f)
                lineTo(550f, 520f)
                lineTo(550f, 640f)
                quadTo(550f, 685.83f, 517.92f, 717.92f)
                quadTo(485.83f, 750f, 440f, 750f)
                lineTo(250f, 750f)
                close()
            }
        }.build()
        return _WallLamp!!
    }

@Suppress("ObjectPropertyName")
private var _WallLamp: ImageVector? = null
