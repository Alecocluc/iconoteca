package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatPaintOff: ImageVector
    get() {
        if (_FormatPaintOff != null) {
            return _FormatPaintOff!!
        }
        _FormatPaintOff = ImageVector.Builder(
            name = "FormatPaintOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 120f)
                lineTo(800f, 560f)
                quadTo(800f, 584f, 782f, 602f)
                quadTo(764f, 620f, 740f, 620f)
                lineTo(706f, 620f)
                lineTo(646f, 560f)
                lineTo(740f, 560f)
                lineTo(740f, 466f)
                lineTo(552f, 466f)
                lineTo(492f, 406f)
                lineTo(740f, 406f)
                lineTo(740f, 180f)
                lineTo(684f, 180f)
                lineTo(684f, 351f)
                lineTo(624f, 351f)
                lineTo(624f, 180f)
                lineTo(553f, 180f)
                lineTo(553f, 265f)
                lineTo(493f, 265f)
                lineTo(493f, 180f)
                lineTo(266f, 180f)
                lineTo(226f, 140f)
                quadTo(241f, 130f, 258.5f, 125f)
                quadTo(276f, 120f, 295f, 120f)
                lineTo(800f, 120f)
                close()
                moveTo(813f, 899f)
                lineTo(583f, 669f)
                lineTo(583f, 820f)
                quadTo(583f, 845f, 565f, 862.5f)
                quadTo(547f, 880f, 523f, 880f)
                lineTo(437f, 880f)
                quadTo(413f, 880f, 395f, 862.5f)
                quadTo(377f, 845f, 377f, 820f)
                lineTo(377f, 620f)
                lineTo(220f, 620f)
                quadTo(196f, 620f, 178f, 602f)
                quadTo(160f, 584f, 160f, 560f)
                lineTo(160f, 246f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(220f, 560f)
                lineTo(474f, 560f)
                lineTo(380f, 466f)
                lineTo(220f, 466f)
                lineTo(220f, 560f)
                close()
                moveTo(220f, 406f)
                lineTo(320f, 406f)
                lineTo(220f, 306f)
                lineTo(220f, 406f)
                close()
                moveTo(474f, 560f)
                lineTo(220f, 560f)
                lineTo(474f, 560f)
                close()
                moveTo(646f, 560f)
                lineTo(740f, 560f)
                lineTo(646f, 560f)
                close()
            }
        }.build()
        return _FormatPaintOff!!
    }

@Suppress("ObjectPropertyName")
private var _FormatPaintOff: ImageVector? = null
