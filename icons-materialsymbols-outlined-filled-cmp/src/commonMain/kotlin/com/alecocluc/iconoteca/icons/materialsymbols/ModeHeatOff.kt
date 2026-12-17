package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ModeHeatOff: ImageVector
    get() {
        if (_ModeHeatOff != null) {
            return _ModeHeatOff!!
        }
        _ModeHeatOff = ImageVector.Builder(
            name = "ModeHeatOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(659f, 745f)
                lineTo(609f, 695f)
                quadTo(604f, 743f, 567.5f, 776.5f)
                quadTo(531f, 810f, 480f, 810f)
                quadTo(426f, 810f, 388f, 772.5f)
                quadTo(350f, 735f, 350f, 682f)
                quadTo(350f, 656f, 359.5f, 633f)
                quadTo(369f, 610f, 388f, 592f)
                lineTo(448f, 534f)
                lineTo(405f, 491f)
                lineTo(346f, 550f)
                quadTo(318f, 577f, 304f, 610.5f)
                quadTo(290f, 644f, 290f, 682f)
                quadTo(290f, 717f, 302.5f, 749f)
                quadTo(315f, 781f, 338f, 807f)
                quadTo(258f, 768f, 209f, 691.5f)
                quadTo(160f, 615f, 160f, 520f)
                quadTo(160f, 460f, 177.5f, 407.5f)
                quadTo(195f, 355f, 224f, 310f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(761f, 675f)
                lineTo(300f, 214f)
                quadTo(365f, 148f, 422.5f, 114f)
                lineTo(480f, 80f)
                lineTo(480f, 212f)
                quadTo(480f, 249f, 505f, 270.5f)
                quadTo(530f, 292f, 561f, 292f)
                quadTo(578f, 292f, 593.5f, 285f)
                quadTo(609f, 278f, 622f, 262f)
                lineTo(640f, 240f)
                quadTo(712f, 282f, 756f, 356.5f)
                quadTo(800f, 431f, 800f, 520f)
                quadTo(800f, 562f, 790f, 601f)
                quadTo(780f, 640f, 761f, 675f)
                close()
            }
        }.build()
        return _ModeHeatOff!!
    }

@Suppress("ObjectPropertyName")
private var _ModeHeatOff: ImageVector? = null
