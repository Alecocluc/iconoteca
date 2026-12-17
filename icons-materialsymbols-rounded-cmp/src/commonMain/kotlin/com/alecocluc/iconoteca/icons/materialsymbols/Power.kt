package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Power: ImageVector
    get() {
        if (_Power != null) {
            return _Power!!
        }
        _Power = ImageVector.Builder(
            name = "Power",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442f, 780f)
                lineTo(518f, 780f)
                lineTo(518f, 698f)
                lineTo(660f, 542f)
                lineTo(660f, 351f)
                lineTo(300f, 351f)
                lineTo(300f, 542f)
                lineTo(442f, 697.7f)
                lineTo(442f, 780f)
                close()
                moveTo(382f, 810f)
                lineTo(382f, 722f)
                lineTo(256f, 583f)
                quadTo(248.35f, 575.14f, 244.17f, 564.79f)
                quadTo(240f, 554.43f, 240f, 543f)
                lineTo(240f, 351f)
                quadTo(240f, 326.25f, 257.63f, 308.62f)
                quadTo(275.25f, 291f, 300f, 291f)
                lineTo(372f, 291f)
                lineTo(342f, 321f)
                lineTo(342f, 150f)
                quadTo(342f, 137.25f, 350.68f, 128.62f)
                quadTo(359.35f, 120f, 372.18f, 120f)
                quadTo(385f, 120f, 393.5f, 128.62f)
                quadTo(402f, 137.25f, 402f, 150f)
                lineTo(402f, 291f)
                lineTo(558f, 291f)
                lineTo(558f, 150f)
                quadTo(558f, 137.25f, 566.68f, 128.62f)
                quadTo(575.35f, 120f, 588.18f, 120f)
                quadTo(601f, 120f, 609.5f, 128.62f)
                quadTo(618f, 137.25f, 618f, 150f)
                lineTo(618f, 321f)
                lineTo(588f, 291f)
                lineTo(660f, 291f)
                quadTo(684.75f, 291f, 702.38f, 308.62f)
                quadTo(720f, 326.25f, 720f, 351f)
                lineTo(720f, 543f)
                quadTo(720f, 554.43f, 715.83f, 564.79f)
                quadTo(711.65f, 575.14f, 704f, 583f)
                lineTo(578f, 722f)
                lineTo(578f, 810f)
                quadTo(578f, 822.75f, 569.38f, 831.37f)
                quadTo(560.75f, 840f, 548f, 840f)
                lineTo(412f, 840f)
                quadTo(399.25f, 840f, 390.63f, 831.37f)
                quadTo(382f, 822.75f, 382f, 810f)
                close()
                moveTo(480f, 565f)
                close()
            }
        }.build()
        return _Power!!
    }

@Suppress("ObjectPropertyName")
private var _Power: ImageVector? = null
