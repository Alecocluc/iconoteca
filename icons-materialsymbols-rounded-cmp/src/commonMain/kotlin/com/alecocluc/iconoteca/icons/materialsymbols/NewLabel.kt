package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NewLabel: ImageVector
    get() {
        if (_NewLabel != null) {
            return _NewLabel!!
        }
        _NewLabel = ImageVector.Builder(
            name = "NewLabel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(611f, 160f)
                quadTo(625.25f, 160f, 638f, 166.37f)
                quadTo(650.75f, 172.75f, 659f, 184f)
                lineTo(854f, 444f)
                quadTo(866f, 459.68f, 866f, 479.84f)
                quadTo(866f, 500f, 854f, 516f)
                lineTo(660f, 776f)
                quadTo(651.75f, 787.25f, 639f, 793.62f)
                quadTo(626.25f, 800f, 612f, 800f)
                lineTo(470f, 800f)
                quadTo(457.25f, 800f, 448.63f, 791.32f)
                quadTo(440f, 782.65f, 440f, 769.82f)
                quadTo(440f, 757f, 448.63f, 748.5f)
                quadTo(457.25f, 740f, 470f, 740f)
                lineTo(611f, 740f)
                lineTo(806f, 480f)
                lineTo(611f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 450f)
                quadTo(140f, 462.75f, 131.32f, 471.37f)
                quadTo(122.65f, 480f, 109.82f, 480f)
                quadTo(97f, 480f, 88.5f, 471.37f)
                quadTo(80f, 462.75f, 80f, 450f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(611f, 160f)
                close()
                moveTo(208.5f, 831.37f)
                quadTo(200f, 822.75f, 200f, 810f)
                lineTo(200f, 720f)
                lineTo(110f, 720f)
                quadTo(97.25f, 720f, 88.63f, 711.32f)
                quadTo(80f, 702.65f, 80f, 689.82f)
                quadTo(80f, 677f, 88.63f, 668.5f)
                quadTo(97.25f, 660f, 110f, 660f)
                lineTo(200f, 660f)
                lineTo(200f, 570f)
                quadTo(200f, 557.25f, 208.68f, 548.62f)
                quadTo(217.35f, 540f, 230.18f, 540f)
                quadTo(243f, 540f, 251.5f, 548.62f)
                quadTo(260f, 557.25f, 260f, 570f)
                lineTo(260f, 660f)
                lineTo(350f, 660f)
                quadTo(362.75f, 660f, 371.38f, 668.68f)
                quadTo(380f, 677.35f, 380f, 690.18f)
                quadTo(380f, 703f, 371.38f, 711.5f)
                quadTo(362.75f, 720f, 350f, 720f)
                lineTo(260f, 720f)
                lineTo(260f, 810f)
                quadTo(260f, 822.75f, 251.32f, 831.37f)
                quadTo(242.65f, 840f, 229.82f, 840f)
                quadTo(217f, 840f, 208.5f, 831.37f)
                close()
                moveTo(473f, 480f)
                close()
            }
        }.build()
        return _NewLabel!!
    }

@Suppress("ObjectPropertyName")
private var _NewLabel: ImageVector? = null
