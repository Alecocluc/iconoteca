package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Summarize: ImageVector
    get() {
        if (_Summarize != null) {
            return _Summarize!!
        }
        _Summarize = ImageVector.Builder(
            name = "Summarize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 330f)
                quadTo(339f, 321f, 339f, 309f)
                quadTo(339f, 297f, 330f, 288f)
                quadTo(321f, 279f, 309f, 279f)
                quadTo(297f, 279f, 288f, 288f)
                quadTo(279f, 297f, 279f, 309f)
                quadTo(279f, 321f, 288f, 330f)
                quadTo(297f, 339f, 309f, 339f)
                quadTo(321f, 339f, 330f, 330f)
                close()
                moveTo(330f, 501f)
                quadTo(339f, 492f, 339f, 480f)
                quadTo(339f, 468f, 330f, 459f)
                quadTo(321f, 450f, 309f, 450f)
                quadTo(297f, 450f, 288f, 459f)
                quadTo(279f, 468f, 279f, 480f)
                quadTo(279f, 492f, 288f, 501f)
                quadTo(297f, 510f, 309f, 510f)
                quadTo(321f, 510f, 330f, 501f)
                close()
                moveTo(330f, 672f)
                quadTo(339f, 663f, 339f, 651f)
                quadTo(339f, 639f, 330f, 630f)
                quadTo(321f, 621f, 309f, 621f)
                quadTo(297f, 621f, 288f, 630f)
                quadTo(279f, 639f, 279f, 651f)
                quadTo(279f, 663f, 288f, 672f)
                quadTo(297f, 681f, 309f, 681f)
                quadTo(321f, 681f, 330f, 672f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(642f, 120f)
                lineTo(840f, 318f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 351.43f)
                lineTo(609f, 351.43f)
                lineTo(609f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 351.43f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Summarize!!
    }

@Suppress("ObjectPropertyName")
private var _Summarize: ImageVector? = null
