package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextSelectMoveUp: ImageVector
    get() {
        if (_TextSelectMoveUp != null) {
            return _TextSelectMoveUp!!
        }
        _TextSelectMoveUp = ImageVector.Builder(
            name = "TextSelectMoveUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 840f)
                lineTo(160f, 840f)
                quadTo(147f, 840f, 138.5f, 831.5f)
                quadTo(130f, 823f, 130f, 810f)
                quadTo(130f, 797f, 138.5f, 788.5f)
                quadTo(147f, 780f, 160f, 780f)
                lineTo(800f, 780f)
                quadTo(813f, 780f, 821.5f, 788.5f)
                quadTo(830f, 797f, 830f, 810f)
                quadTo(830f, 823f, 821.5f, 831.5f)
                quadTo(813f, 840f, 800f, 840f)
                close()
                moveTo(450f, 409f)
                lineTo(397f, 461f)
                quadTo(388f, 469f, 376f, 469.5f)
                quadTo(364f, 470f, 355f, 461f)
                quadTo(346f, 452f, 346f, 440f)
                quadTo(346f, 428f, 355f, 419f)
                lineTo(459f, 315f)
                quadTo(468f, 306f, 480f, 306f)
                quadTo(492f, 306f, 501f, 315f)
                lineTo(605f, 419f)
                quadTo(614f, 428f, 614f, 440f)
                quadTo(614f, 452f, 605f, 461f)
                quadTo(596f, 470f, 584f, 469.5f)
                quadTo(572f, 469f, 563f, 461f)
                lineTo(510f, 409f)
                lineTo(510f, 640f)
                quadTo(510f, 653f, 501.5f, 661.5f)
                quadTo(493f, 670f, 480f, 670f)
                quadTo(467f, 670f, 458.5f, 661.5f)
                quadTo(450f, 653f, 450f, 640f)
                lineTo(450f, 409f)
                close()
                moveTo(800f, 180f)
                lineTo(160f, 180f)
                quadTo(147f, 180f, 138.5f, 171.5f)
                quadTo(130f, 163f, 130f, 150f)
                quadTo(130f, 137f, 138.5f, 128.5f)
                quadTo(147f, 120f, 160f, 120f)
                lineTo(800f, 120f)
                quadTo(813f, 120f, 821.5f, 128.5f)
                quadTo(830f, 137f, 830f, 150f)
                quadTo(830f, 163f, 821.5f, 171.5f)
                quadTo(813f, 180f, 800f, 180f)
                close()
            }
        }.build()
        return _TextSelectMoveUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextSelectMoveUp: ImageVector? = null
