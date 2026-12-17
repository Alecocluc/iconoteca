package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CompassCalibration: ImageVector
    get() {
        if (_CompassCalibration != null) {
            return _CompassCalibration!!
        }
        _CompassCalibration = ImageVector.Builder(
            name = "CompassCalibration",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344.5f, 824.5f)
                quadTo(288f, 768f, 288f, 689f)
                quadTo(288f, 610f, 344.5f, 553.5f)
                quadTo(401f, 497f, 480f, 497f)
                quadTo(559f, 497f, 615.5f, 553.5f)
                quadTo(672f, 610f, 672f, 689f)
                quadTo(672f, 768f, 615.5f, 824.5f)
                quadTo(559f, 881f, 480f, 881f)
                quadTo(401f, 881f, 344.5f, 824.5f)
                close()
                moveTo(573.5f, 782.5f)
                quadTo(612f, 744f, 612f, 689f)
                quadTo(612f, 634f, 573.5f, 595.5f)
                quadTo(535f, 557f, 480f, 557f)
                quadTo(425f, 557f, 386.5f, 595.5f)
                quadTo(348f, 634f, 348f, 689f)
                quadTo(348f, 744f, 386.5f, 782.5f)
                quadTo(425f, 821f, 480f, 821f)
                quadTo(535f, 821f, 573.5f, 782.5f)
                close()
                moveTo(376f, 399f)
                quadTo(326f, 418f, 284f, 452f)
                quadTo(275f, 460f, 263.5f, 459f)
                quadTo(252f, 458f, 244f, 450f)
                lineTo(104f, 310f)
                quadTo(94f, 300f, 94.5f, 286.5f)
                quadTo(95f, 273f, 106f, 265f)
                quadTo(187f, 200f, 281.5f, 160f)
                quadTo(376f, 120f, 480f, 120f)
                quadTo(584f, 120f, 678.5f, 160f)
                quadTo(773f, 200f, 854f, 265f)
                quadTo(865f, 273f, 865.5f, 286.5f)
                quadTo(866f, 300f, 856f, 310f)
                lineTo(716f, 450f)
                quadTo(708f, 458f, 696.5f, 459f)
                quadTo(685f, 460f, 676f, 452f)
                quadTo(634f, 418f, 584f, 399f)
                quadTo(534f, 380f, 480f, 380f)
                quadTo(426f, 380f, 376f, 399f)
                close()
                moveTo(266f, 387f)
                quadTo(317f, 355f, 370f, 337.5f)
                quadTo(423f, 320f, 480f, 320f)
                quadTo(537f, 320f, 591f, 336f)
                quadTo(645f, 352f, 694f, 387f)
                lineTo(791f, 290f)
                quadTo(725f, 239f, 644.5f, 209.5f)
                quadTo(564f, 180f, 480f, 180f)
                quadTo(396f, 180f, 316f, 209.5f)
                quadTo(236f, 239f, 169f, 290f)
                lineTo(266f, 387f)
                close()
                moveTo(480f, 320f)
                close()
                moveTo(480f, 689f)
                close()
            }
        }.build()
        return _CompassCalibration!!
    }

@Suppress("ObjectPropertyName")
private var _CompassCalibration: ImageVector? = null
