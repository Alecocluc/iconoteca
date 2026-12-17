package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextRotationAngleup: ImageVector
    get() {
        if (_TextRotationAngleup != null) {
            return _TextRotationAngleup!!
        }
        _TextRotationAngleup = ImageVector.Builder(
            name = "TextRotationAngleup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(781f, 462f)
                lineTo(396f, 847f)
                quadTo(387f, 856f, 375f, 856f)
                quadTo(363f, 856f, 354f, 847f)
                quadTo(345f, 838f, 345f, 826f)
                quadTo(345f, 814f, 354f, 805f)
                lineTo(739f, 420f)
                lineTo(691f, 420f)
                quadTo(678f, 420f, 669.5f, 411.5f)
                quadTo(661f, 403f, 661f, 390f)
                quadTo(661f, 377f, 669.5f, 368.5f)
                quadTo(678f, 360f, 691f, 360f)
                lineTo(811f, 360f)
                quadTo(824f, 360f, 832.5f, 368.5f)
                quadTo(841f, 377f, 841f, 390f)
                lineTo(841f, 510f)
                quadTo(841f, 523f, 832.5f, 531.5f)
                quadTo(824f, 540f, 811f, 540f)
                quadTo(798f, 540f, 789.5f, 531.5f)
                quadTo(781f, 523f, 781f, 510f)
                lineTo(781f, 462f)
                close()
                moveTo(314f, 474f)
                lineTo(361f, 573f)
                quadTo(365f, 581f, 363f, 588.5f)
                quadTo(361f, 596f, 356f, 602f)
                quadTo(346f, 612f, 332.5f, 609.5f)
                quadTo(319f, 607f, 313f, 594f)
                lineTo(143f, 217f)
                quadTo(139f, 209f, 140.5f, 201f)
                quadTo(142f, 193f, 148f, 187f)
                lineTo(162f, 173f)
                quadTo(168f, 167f, 176f, 165.5f)
                quadTo(184f, 164f, 192f, 168f)
                lineTo(570f, 339f)
                quadTo(582f, 344f, 584.5f, 357.5f)
                quadTo(587f, 371f, 577f, 381f)
                quadTo(571f, 387f, 563.5f, 388.5f)
                quadTo(556f, 390f, 548f, 386f)
                lineTo(450f, 340f)
                lineTo(314f, 474f)
                close()
                moveTo(292f, 430f)
                lineTo(406f, 318f)
                lineTo(196f, 219f)
                lineTo(193f, 221f)
                lineTo(292f, 430f)
                close()
            }
        }.build()
        return _TextRotationAngleup!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationAngleup: ImageVector? = null
