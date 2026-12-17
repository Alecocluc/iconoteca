package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HealthAndSafety: ImageVector
    get() {
        if (_HealthAndSafety != null) {
            return _HealthAndSafety!!
        }
        _HealthAndSafety = ImageVector.Builder(
            name = "HealthAndSafety",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 500f)
                lineTo(440f, 577f)
                quadTo(440f, 586f, 447f, 593f)
                quadTo(454f, 600f, 463f, 600f)
                lineTo(498f, 600f)
                quadTo(507f, 600f, 513.5f, 593f)
                quadTo(520f, 586f, 520f, 577f)
                lineTo(520f, 500f)
                lineTo(598f, 500f)
                quadTo(607f, 500f, 613.5f, 493f)
                quadTo(620f, 486f, 620f, 477f)
                lineTo(620f, 442f)
                quadTo(620f, 433f, 613.5f, 426.5f)
                quadTo(607f, 420f, 598f, 420f)
                lineTo(520f, 420f)
                lineTo(520f, 342f)
                quadTo(520f, 333f, 513.5f, 326.5f)
                quadTo(507f, 320f, 498f, 320f)
                lineTo(463f, 320f)
                quadTo(454f, 320f, 447f, 326.5f)
                quadTo(440f, 333f, 440f, 342f)
                lineTo(440f, 420f)
                lineTo(363f, 420f)
                quadTo(354f, 420f, 347f, 426.5f)
                quadTo(340f, 433f, 340f, 442f)
                lineTo(340f, 477f)
                quadTo(340f, 486f, 347f, 493f)
                quadTo(354f, 500f, 363f, 500f)
                lineTo(440f, 500f)
                close()
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
            }
        }.build()
        return _HealthAndSafety!!
    }

@Suppress("ObjectPropertyName")
private var _HealthAndSafety: ImageVector? = null
