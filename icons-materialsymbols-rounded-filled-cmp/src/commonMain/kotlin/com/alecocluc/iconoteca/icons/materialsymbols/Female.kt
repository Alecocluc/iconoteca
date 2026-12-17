package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Female: ImageVector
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
                moveTo(450f, 760f)
                lineTo(400f, 760f)
                quadTo(387.25f, 760f, 378.63f, 751.32f)
                quadTo(370f, 742.65f, 370f, 729.82f)
                quadTo(370f, 717f, 378.63f, 708.5f)
                quadTo(387.25f, 700f, 400f, 700f)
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
                lineTo(560f, 700f)
                quadTo(572.75f, 700f, 581.38f, 708.68f)
                quadTo(590f, 717.35f, 590f, 730.18f)
                quadTo(590f, 743f, 581.38f, 751.5f)
                quadTo(572.75f, 760f, 560f, 760f)
                lineTo(510f, 760f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                lineTo(450f, 760f)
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
