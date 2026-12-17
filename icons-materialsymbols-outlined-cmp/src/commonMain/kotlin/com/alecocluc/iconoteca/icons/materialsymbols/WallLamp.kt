package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WallLamp: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 600f)
                lineTo(180f, 600f)
                lineTo(180f, 840f)
                lineTo(120f, 840f)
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
                moveTo(220f, 750f)
                lineTo(220f, 690f)
                lineTo(440f, 690f)
                quadTo(461f, 690f, 475.5f, 675.5f)
                quadTo(490f, 661f, 490f, 640f)
                lineTo(490f, 520f)
                lineTo(266f, 520f)
                quadTo(251f, 520f, 242f, 507.5f)
                quadTo(233f, 495f, 238f, 481f)
                lineTo(340f, 141f)
                quadTo(343f, 131f, 350.5f, 125.5f)
                quadTo(358f, 120f, 368f, 120f)
                lineTo(672f, 120f)
                quadTo(682f, 120f, 689.5f, 125.5f)
                quadTo(697f, 131f, 700f, 141f)
                lineTo(802f, 481f)
                quadTo(807f, 495f, 798f, 507.5f)
                quadTo(789f, 520f, 774f, 520f)
                lineTo(550f, 520f)
                lineTo(550f, 640f)
                quadTo(550f, 686f, 518f, 718f)
                quadTo(486f, 750f, 440f, 750f)
                lineTo(220f, 750f)
                close()
            }
        }.build()
        return _WallLamp!!
    }

@Suppress("ObjectPropertyName")
private var _WallLamp: ImageVector? = null
