package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Rubric: ImageVector
    get() {
        if (_Rubric != null) {
            return _Rubric!!
        }
        _Rubric = ImageVector.Builder(
            name = "Rubric",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764.75f, 120f, 782.38f, 137.62f)
                quadTo(800f, 155.25f, 800f, 180f)
                lineTo(800f, 450f)
                quadTo(800f, 474.75f, 782.38f, 492.37f)
                quadTo(764.75f, 510f, 740f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 615f)
                lineTo(420f, 615f)
                quadTo(432.75f, 615f, 441.38f, 623.68f)
                quadTo(450f, 632.35f, 450f, 645.18f)
                quadTo(450f, 658f, 441.38f, 666.5f)
                quadTo(432.75f, 675f, 420f, 675f)
                lineTo(220f, 675f)
                lineTo(220f, 780f)
                lineTo(420f, 780f)
                quadTo(432.75f, 780f, 441.38f, 788.68f)
                quadTo(450f, 797.35f, 450f, 810.18f)
                quadTo(450f, 823f, 441.38f, 831.5f)
                quadTo(432.75f, 840f, 420f, 840f)
                lineTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                close()
                moveTo(634f, 754f)
                lineTo(765f, 623f)
                quadTo(774f, 614f, 786f, 614.5f)
                quadTo(798f, 615f, 807f, 624f)
                quadTo(816f, 633f, 816f, 645.5f)
                quadTo(816f, 658f, 807f, 667f)
                lineTo(655f, 819f)
                quadTo(646f, 828f, 634f, 828f)
                quadTo(622f, 828f, 613f, 819f)
                lineTo(541f, 747f)
                quadTo(532f, 738f, 532.5f, 725.5f)
                quadTo(533f, 713f, 542f, 704f)
                quadTo(551f, 695f, 563.5f, 695f)
                quadTo(576f, 695f, 585f, 704f)
                lineTo(634f, 754f)
                close()
                moveTo(220f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 345f)
                lineTo(220f, 345f)
                lineTo(220f, 450f)
                close()
                moveTo(510f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 345f)
                lineTo(510f, 345f)
                lineTo(510f, 450f)
                close()
                moveTo(220f, 285f)
                lineTo(450f, 285f)
                lineTo(450f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 285f)
                close()
                moveTo(510f, 285f)
                lineTo(740f, 285f)
                lineTo(740f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 285f)
                close()
            }
        }.build()
        return _Rubric!!
    }

@Suppress("ObjectPropertyName")
private var _Rubric: ImageVector? = null
