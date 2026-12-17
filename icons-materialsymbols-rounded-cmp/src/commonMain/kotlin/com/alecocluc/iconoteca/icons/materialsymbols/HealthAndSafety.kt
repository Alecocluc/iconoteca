package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HealthAndSafety: ImageVector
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
                quadTo(507.35f, 600f, 513.67f, 593f)
                quadTo(520f, 586f, 520f, 577f)
                lineTo(520f, 500f)
                lineTo(598f, 500f)
                quadTo(607.35f, 500f, 613.67f, 493f)
                quadTo(620f, 486f, 620f, 477f)
                lineTo(620f, 442f)
                quadTo(620f, 432.65f, 613.67f, 426.33f)
                quadTo(607.35f, 420f, 598f, 420f)
                lineTo(520f, 420f)
                lineTo(520f, 342f)
                quadTo(520f, 332.65f, 513.67f, 326.33f)
                quadTo(507.35f, 320f, 498f, 320f)
                lineTo(463f, 320f)
                quadTo(454f, 320f, 447f, 326.33f)
                quadTo(440f, 332.65f, 440f, 342f)
                lineTo(440f, 420f)
                lineTo(363f, 420f)
                quadTo(354f, 420f, 347f, 426.33f)
                quadTo(340f, 432.65f, 340f, 442f)
                lineTo(340f, 477f)
                quadTo(340f, 486f, 347f, 493f)
                quadTo(354f, 500f, 363f, 500f)
                lineTo(440f, 500f)
                close()
                moveTo(470.12f, 875f)
                quadTo(465.56f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 436.89f)
                lineTo(160f, 241f)
                quadTo(160f, 221.74f, 170.88f, 206.34f)
                quadTo(181.75f, 190.93f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778.25f, 190.93f, 789.13f, 206.34f)
                quadTo(800f, 221.74f, 800f, 241f)
                lineTo(800f, 436.89f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494.44f, 874f, 489.88f, 875f)
                quadTo(485.32f, 876f, 480f, 876f)
                quadTo(474.68f, 876f, 470.12f, 875f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _HealthAndSafety!!
    }

@Suppress("ObjectPropertyName")
private var _HealthAndSafety: ImageVector? = null
