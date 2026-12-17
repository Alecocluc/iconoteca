package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextSelectMoveDown: ImageVector
    get() {
        if (_TextSelectMoveDown != null) {
            return _TextSelectMoveDown!!
        }
        _TextSelectMoveDown = ImageVector.Builder(
            name = "TextSelectMoveDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 180f)
                quadTo(147f, 180f, 138.5f, 171.5f)
                quadTo(130f, 163f, 130f, 150f)
                quadTo(130f, 137f, 138.5f, 128.5f)
                quadTo(147f, 120f, 160f, 120f)
                lineTo(800f, 120f)
                quadTo(813f, 120f, 821.5f, 128.5f)
                quadTo(830f, 137f, 830f, 150f)
                quadTo(830f, 163f, 821.5f, 171.5f)
                quadTo(813f, 180f, 800f, 180f)
                lineTo(160f, 180f)
                close()
                moveTo(459f, 645f)
                lineTo(355f, 541f)
                quadTo(346f, 532f, 346f, 520f)
                quadTo(346f, 508f, 355f, 499f)
                quadTo(364f, 490f, 376f, 490.5f)
                quadTo(388f, 491f, 397f, 499f)
                lineTo(450f, 551f)
                lineTo(450f, 320f)
                quadTo(450f, 307f, 458.5f, 298.5f)
                quadTo(467f, 290f, 480f, 290f)
                quadTo(493f, 290f, 501.5f, 298.5f)
                quadTo(510f, 307f, 510f, 320f)
                lineTo(510f, 551f)
                lineTo(563f, 499f)
                quadTo(572f, 491f, 584f, 490.5f)
                quadTo(596f, 490f, 605f, 499f)
                quadTo(614f, 508f, 614f, 520f)
                quadTo(614f, 532f, 605f, 541f)
                lineTo(501f, 645f)
                quadTo(492f, 654f, 480f, 654f)
                quadTo(468f, 654f, 459f, 645f)
                close()
                moveTo(160f, 840f)
                quadTo(147f, 840f, 138.5f, 831.5f)
                quadTo(130f, 823f, 130f, 810f)
                quadTo(130f, 797f, 138.5f, 788.5f)
                quadTo(147f, 780f, 160f, 780f)
                lineTo(800f, 780f)
                quadTo(813f, 780f, 821.5f, 788.5f)
                quadTo(830f, 797f, 830f, 810f)
                quadTo(830f, 823f, 821.5f, 831.5f)
                quadTo(813f, 840f, 800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _TextSelectMoveDown!!
    }

@Suppress("ObjectPropertyName")
private var _TextSelectMoveDown: ImageVector? = null
