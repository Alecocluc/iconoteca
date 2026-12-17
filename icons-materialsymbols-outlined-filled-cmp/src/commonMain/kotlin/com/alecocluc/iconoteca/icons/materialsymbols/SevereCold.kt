package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SevereCold: ImageVector
    get() {
        if (_SevereCold != null) {
            return _SevereCold!!
        }
        _SevereCold = ImageVector.Builder(
            name = "SevereCold",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(810f, 390f)
                quadTo(798f, 390f, 789f, 381f)
                quadTo(780f, 372f, 780f, 360f)
                quadTo(780f, 347f, 789f, 338.5f)
                quadTo(798f, 330f, 810f, 330f)
                quadTo(823f, 330f, 831.5f, 338.5f)
                quadTo(840f, 347f, 840f, 360f)
                quadTo(840f, 372f, 831.5f, 381f)
                quadTo(823f, 390f, 810f, 390f)
                close()
                moveTo(400f, 880f)
                lineTo(400f, 722f)
                lineTo(286f, 836f)
                lineTo(244f, 794f)
                lineTo(400f, 638f)
                lineTo(400f, 560f)
                lineTo(322f, 560f)
                lineTo(166f, 716f)
                lineTo(124f, 674f)
                lineTo(238f, 560f)
                lineTo(80f, 560f)
                lineTo(80f, 500f)
                lineTo(238f, 500f)
                lineTo(124f, 386f)
                lineTo(166f, 344f)
                lineTo(322f, 500f)
                lineTo(400f, 500f)
                lineTo(400f, 422f)
                lineTo(244f, 266f)
                lineTo(286f, 224f)
                lineTo(400f, 338f)
                lineTo(400f, 180f)
                lineTo(460f, 180f)
                lineTo(460f, 338f)
                lineTo(574f, 224f)
                lineTo(616f, 266f)
                lineTo(460f, 422f)
                lineTo(460f, 500f)
                lineTo(780f, 500f)
                lineTo(780f, 560f)
                lineTo(622f, 560f)
                lineTo(736f, 674f)
                lineTo(694f, 716f)
                lineTo(538f, 560f)
                lineTo(460f, 560f)
                lineTo(460f, 638f)
                lineTo(616f, 794f)
                lineTo(574f, 836f)
                lineTo(460f, 722f)
                lineTo(460f, 880f)
                lineTo(400f, 880f)
                close()
                moveTo(780f, 270f)
                lineTo(780f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 270f)
                lineTo(780f, 270f)
                close()
            }
        }.build()
        return _SevereCold!!
    }

@Suppress("ObjectPropertyName")
private var _SevereCold: ImageVector? = null
