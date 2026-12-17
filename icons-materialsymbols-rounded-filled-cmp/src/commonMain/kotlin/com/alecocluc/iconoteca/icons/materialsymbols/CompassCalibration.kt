package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CompassCalibration: ImageVector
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
            }
        }.build()
        return _CompassCalibration!!
    }

@Suppress("ObjectPropertyName")
private var _CompassCalibration: ImageVector? = null
