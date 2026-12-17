package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileBlock: ImageVector
    get() {
        if (_MobileBlock != null) {
            return _MobileBlock!!
        }
        _MobileBlock = ImageVector.Builder(
            name = "MobileBlock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(479f, 640f)
                quadTo(545f, 640f, 592f, 593f)
                quadTo(639f, 546f, 639f, 480f)
                quadTo(639f, 414f, 592f, 367f)
                quadTo(545f, 320f, 479f, 320f)
                quadTo(413f, 320f, 366f, 367f)
                quadTo(319f, 414f, 319f, 480f)
                quadTo(319f, 546f, 366f, 593f)
                quadTo(413f, 640f, 479f, 640f)
                close()
                moveTo(479f, 590f)
                quadTo(432.8f, 590f, 400.9f, 557.5f)
                quadTo(369f, 525f, 369f, 479f)
                quadTo(369f, 463.91f, 373.5f, 449.46f)
                quadTo(378f, 435f, 386f, 422f)
                lineTo(537f, 573f)
                quadTo(525f, 582f, 509.89f, 586f)
                quadTo(494.77f, 590f, 479f, 590f)
                close()
                moveTo(573f, 538f)
                lineTo(421f, 386f)
                quadTo(433f, 378f, 448.11f, 374f)
                quadTo(463.23f, 370f, 479f, 370f)
                quadTo(525.2f, 370f, 557.1f, 401.9f)
                quadTo(589f, 433.8f, 589f, 480f)
                quadTo(589f, 495.43f, 585f, 510.21f)
                quadTo(581f, 525f, 573f, 538f)
                close()
            }
        }.build()
        return _MobileBlock!!
    }

@Suppress("ObjectPropertyName")
private var _MobileBlock: ImageVector? = null
