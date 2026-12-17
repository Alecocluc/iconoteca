package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ExposureNeg2: ImageVector
    get() {
        if (_ExposureNeg2 != null) {
            return _ExposureNeg2!!
        }
        _ExposureNeg2 = ImageVector.Builder(
            name = "ExposureNeg2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(810f, 760f)
                lineTo(508f, 760f)
                quadTo(498f, 760f, 491f, 753f)
                quadTo(484f, 746f, 484f, 736f)
                lineTo(484f, 700f)
                quadTo(484f, 696f, 491f, 683f)
                lineTo(691f, 479f)
                quadTo(725f, 444f, 740.5f, 415f)
                quadTo(756f, 386f, 756f, 355f)
                quadTo(756f, 313f, 731f, 288.5f)
                quadTo(706f, 264f, 662f, 264f)
                quadTo(633f, 264f, 609f, 275.5f)
                quadTo(585f, 287f, 570f, 307f)
                quadTo(562f, 318f, 549.5f, 321.5f)
                quadTo(537f, 325f, 525f, 320f)
                quadTo(512f, 315f, 506f, 304f)
                quadTo(500f, 293f, 507f, 282f)
                quadTo(530f, 244f, 571.5f, 222f)
                quadTo(613f, 200f, 662f, 200f)
                quadTo(733f, 200f, 777.5f, 243f)
                quadTo(822f, 286f, 822f, 355f)
                quadTo(822f, 396f, 803f, 434f)
                quadTo(784f, 472f, 739f, 517f)
                lineTo(563f, 697f)
                lineTo(565f, 700f)
                lineTo(810f, 700f)
                quadTo(823f, 700f, 831.5f, 708.5f)
                quadTo(840f, 717f, 840f, 730f)
                quadTo(840f, 743f, 831.5f, 751.5f)
                quadTo(823f, 760f, 810f, 760f)
                close()
                moveTo(370f, 550f)
                lineTo(150f, 550f)
                quadTo(137f, 550f, 128.5f, 541.5f)
                quadTo(120f, 533f, 120f, 520f)
                quadTo(120f, 507f, 128.5f, 498.5f)
                quadTo(137f, 490f, 150f, 490f)
                lineTo(370f, 490f)
                quadTo(383f, 490f, 391.5f, 498.5f)
                quadTo(400f, 507f, 400f, 520f)
                quadTo(400f, 533f, 391.5f, 541.5f)
                quadTo(383f, 550f, 370f, 550f)
                close()
            }
        }.build()
        return _ExposureNeg2!!
    }

@Suppress("ObjectPropertyName")
private var _ExposureNeg2: ImageVector? = null
