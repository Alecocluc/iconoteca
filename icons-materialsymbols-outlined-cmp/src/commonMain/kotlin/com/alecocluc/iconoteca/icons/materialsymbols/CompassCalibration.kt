package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CompassCalibration: ImageVector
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
                moveTo(263f, 469f)
                lineTo(80f, 286f)
                quadTo(161f, 212f, 264f, 166f)
                quadTo(367f, 120f, 480f, 120f)
                quadTo(593f, 120f, 696f, 166f)
                quadTo(799f, 212f, 880f, 286f)
                lineTo(697f, 469f)
                quadTo(652f, 428f, 597.5f, 404f)
                quadTo(543f, 380f, 480f, 380f)
                quadTo(417f, 380f, 362.5f, 404f)
                quadTo(308f, 428f, 263f, 469f)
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
