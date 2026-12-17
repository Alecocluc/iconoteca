package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Female: ImageVector
    get() {
        if (_Female != null) {
            return _Female!!
        }
        _Female = ImageVector.Builder(
            name = "Female",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 760f)
                lineTo(370f, 760f)
                lineTo(370f, 700f)
                lineTo(450f, 700f)
                lineTo(450f, 598f)
                quadTo(368f, 587f, 314f, 524.29f)
                quadTo(260f, 461.59f, 260f, 379f)
                quadTo(260f, 287.58f, 324.5f, 223.79f)
                quadTo(389f, 160f, 480f, 160f)
                quadTo(571f, 160f, 635.5f, 223.79f)
                quadTo(700f, 287.58f, 700f, 379f)
                quadTo(700f, 461.59f, 646f, 524.29f)
                quadTo(592f, 587f, 510f, 598f)
                lineTo(510f, 700f)
                lineTo(590f, 700f)
                lineTo(590f, 760f)
                lineTo(510f, 760f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(593f, 493.2f)
                quadTo(640f, 446.4f, 640f, 380.2f)
                quadTo(640f, 314f, 593.2f, 267f)
                quadTo(546.4f, 220f, 480.2f, 220f)
                quadTo(414f, 220f, 367f, 266.8f)
                quadTo(320f, 313.6f, 320f, 379.8f)
                quadTo(320f, 446f, 366.8f, 493f)
                quadTo(413.6f, 540f, 479.8f, 540f)
                quadTo(546f, 540f, 593f, 493.2f)
                close()
            }
        }.build()
        return _Female!!
    }

@Suppress("ObjectPropertyName")
private var _Female: ImageVector? = null
