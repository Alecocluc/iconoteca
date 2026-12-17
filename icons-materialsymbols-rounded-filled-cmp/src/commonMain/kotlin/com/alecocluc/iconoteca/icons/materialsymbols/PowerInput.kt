package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PowerInput: ImageVector
    get() {
        if (_PowerInput != null) {
            return _PowerInput!!
        }
        _PowerInput = ImageVector.Builder(
            name = "PowerInput",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 570f)
                quadTo(97.25f, 570f, 88.63f, 561.32f)
                quadTo(80f, 552.65f, 80f, 539.82f)
                quadTo(80f, 527f, 88.63f, 518.5f)
                quadTo(97.25f, 510f, 110f, 510f)
                lineTo(264f, 510f)
                quadTo(276.75f, 510f, 285.38f, 518.68f)
                quadTo(294f, 527.35f, 294f, 540.18f)
                quadTo(294f, 553f, 285.38f, 561.5f)
                quadTo(276.75f, 570f, 264f, 570f)
                lineTo(110f, 570f)
                close()
                moveTo(383f, 570f)
                quadTo(370f, 570f, 362f, 561.32f)
                quadTo(354f, 552.65f, 354f, 539.82f)
                quadTo(354f, 527f, 362.63f, 518.5f)
                quadTo(371.25f, 510f, 384f, 510f)
                lineTo(537f, 510f)
                quadTo(549.75f, 510f, 558.38f, 518.68f)
                quadTo(567f, 527.35f, 567f, 540.18f)
                quadTo(567f, 553f, 558.38f, 561.5f)
                quadTo(549.75f, 570f, 537f, 570f)
                lineTo(383f, 570f)
                close()
                moveTo(656f, 570f)
                quadTo(643f, 570f, 635f, 561.32f)
                quadTo(627f, 552.65f, 627f, 539.82f)
                quadTo(627f, 527f, 635.63f, 518.5f)
                quadTo(644.25f, 510f, 657f, 510f)
                lineTo(810f, 510f)
                quadTo(822.75f, 510f, 831.38f, 518.68f)
                quadTo(840f, 527.35f, 840f, 540.18f)
                quadTo(840f, 553f, 831.38f, 561.5f)
                quadTo(822.75f, 570f, 810f, 570f)
                lineTo(656f, 570f)
                close()
                moveTo(110f, 450f)
                quadTo(97.25f, 450f, 88.63f, 441.32f)
                quadTo(80f, 432.65f, 80f, 419.82f)
                quadTo(80f, 407f, 88.63f, 398.5f)
                quadTo(97.25f, 390f, 110f, 390f)
                lineTo(810f, 390f)
                quadTo(822.75f, 390f, 831.38f, 398.68f)
                quadTo(840f, 407.35f, 840f, 420.18f)
                quadTo(840f, 433f, 831.38f, 441.5f)
                quadTo(822.75f, 450f, 810f, 450f)
                lineTo(110f, 450f)
                close()
            }
        }.build()
        return _PowerInput!!
    }

@Suppress("ObjectPropertyName")
private var _PowerInput: ImageVector? = null
