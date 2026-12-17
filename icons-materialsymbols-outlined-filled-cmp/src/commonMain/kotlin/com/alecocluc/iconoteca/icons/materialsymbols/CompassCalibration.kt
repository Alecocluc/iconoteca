package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CompassCalibration: ImageVector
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
            }
        }.build()
        return _CompassCalibration!!
    }

@Suppress("ObjectPropertyName")
private var _CompassCalibration: ImageVector? = null
