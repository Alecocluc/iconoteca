package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Nephrology: ImageVector
    get() {
        if (_Nephrology != null) {
            return _Nephrology!!
        }
        _Nephrology = ImageVector.Builder(
            name = "Nephrology",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680f)
                quadTo(221f, 680f, 150.5f, 613.5f)
                quadTo(80f, 547f, 80f, 450f)
                lineTo(80f, 350f)
                quadTo(80f, 253f, 150.5f, 186.5f)
                quadTo(221f, 120f, 320f, 120f)
                quadTo(366f, 120f, 398f, 152f)
                quadTo(430f, 184f, 430f, 230f)
                quadTo(430f, 276f, 398f, 308f)
                quadTo(366f, 340f, 320f, 340f)
                lineTo(320f, 460f)
                quadTo(366f, 460f, 398f, 492f)
                quadTo(430f, 524f, 430f, 570f)
                lineTo(430f, 810f)
                quadTo(430f, 823f, 421.5f, 831.5f)
                quadTo(413f, 840f, 400f, 840f)
                quadTo(387f, 840f, 378.5f, 831.5f)
                quadTo(370f, 823f, 370f, 810f)
                lineTo(370f, 668f)
                quadTo(359f, 674f, 346f, 677f)
                quadTo(333f, 680f, 320f, 680f)
                close()
                moveTo(640f, 680f)
                quadTo(627f, 680f, 614f, 677f)
                quadTo(601f, 674f, 590f, 668f)
                lineTo(590f, 810f)
                quadTo(590f, 823f, 581.5f, 831.5f)
                quadTo(573f, 840f, 560f, 840f)
                quadTo(547f, 840f, 538.5f, 831.5f)
                quadTo(530f, 823f, 530f, 810f)
                lineTo(530f, 570f)
                quadTo(530f, 524f, 562f, 492f)
                quadTo(594f, 460f, 640f, 460f)
                lineTo(640f, 340f)
                quadTo(594f, 340f, 562f, 308f)
                quadTo(530f, 276f, 530f, 230f)
                quadTo(530f, 184f, 562f, 152f)
                quadTo(594f, 120f, 640f, 120f)
                quadTo(739f, 120f, 809.5f, 186.5f)
                quadTo(880f, 253f, 880f, 350f)
                lineTo(880f, 450f)
                quadTo(880f, 547f, 809.5f, 613.5f)
                quadTo(739f, 680f, 640f, 680f)
                close()
            }
        }.build()
        return _Nephrology!!
    }

@Suppress("ObjectPropertyName")
private var _Nephrology: ImageVector? = null
