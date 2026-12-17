package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ElectricMeter: ImageVector
    get() {
        if (_ElectricMeter != null) {
            return _ElectricMeter!!
        }
        _ElectricMeter = ImageVector.Builder(
            name = "ElectricMeter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 880f)
                lineTo(360f, 778f)
                quadTo(254f, 741f, 187f, 648.5f)
                quadTo(120f, 556f, 120f, 438f)
                quadTo(120f, 363f, 148.5f, 297.5f)
                quadTo(177f, 232f, 225.5f, 183.5f)
                quadTo(274f, 135f, 339.5f, 106.5f)
                quadTo(405f, 78f, 479f, 78f)
                quadTo(553f, 78f, 619f, 106.5f)
                quadTo(685f, 135f, 734f, 183.5f)
                quadTo(783f, 232f, 811.5f, 297.5f)
                quadTo(840f, 363f, 840f, 438f)
                quadTo(840f, 556f, 772.5f, 647.5f)
                quadTo(705f, 739f, 600f, 777f)
                lineTo(600f, 880f)
                lineTo(540f, 880f)
                lineTo(540f, 793f)
                quadTo(525f, 795f, 510f, 796.5f)
                quadTo(495f, 798f, 479f, 798f)
                quadTo(464f, 798f, 449f, 796.5f)
                quadTo(434f, 795f, 420f, 793f)
                lineTo(420f, 880f)
                lineTo(360f, 880f)
                close()
                moveTo(692.5f, 652.5f)
                quadTo(780f, 565f, 780f, 440f)
                quadTo(780f, 315f, 692.5f, 227.5f)
                quadTo(605f, 140f, 480f, 140f)
                quadTo(355f, 140f, 267.5f, 227.5f)
                quadTo(180f, 315f, 180f, 440f)
                quadTo(180f, 565f, 267.5f, 652.5f)
                quadTo(355f, 740f, 480f, 740f)
                quadTo(605f, 740f, 692.5f, 652.5f)
                close()
                moveTo(320f, 350f)
                lineTo(640f, 350f)
                lineTo(640f, 290f)
                lineTo(320f, 290f)
                lineTo(320f, 350f)
                close()
                moveTo(443f, 673f)
                lineTo(556f, 560f)
                lineTo(506f, 510f)
                lineTo(563f, 453f)
                lineTo(517f, 407f)
                lineTo(404f, 520f)
                lineTo(454f, 570f)
                lineTo(397f, 627f)
                lineTo(443f, 673f)
                close()
                moveTo(480f, 440f)
                close()
            }
        }.build()
        return _ElectricMeter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricMeter: ImageVector? = null
