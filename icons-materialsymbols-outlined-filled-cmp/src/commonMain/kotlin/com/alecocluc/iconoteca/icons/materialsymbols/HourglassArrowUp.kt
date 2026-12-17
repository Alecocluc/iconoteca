package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HourglassArrowUp: ImageVector
    get() {
        if (_HourglassArrowUp != null) {
            return _HourglassArrowUp!!
        }
        _HourglassArrowUp = ImageVector.Builder(
            name = "HourglassArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 800f)
                lineTo(100f, 740f)
                lineTo(160f, 740f)
                lineTo(160f, 632f)
                quadTo(160f, 584f, 185f, 543f)
                quadTo(210f, 502f, 252f, 479f)
                quadTo(210f, 456f, 185f, 416f)
                quadTo(160f, 376f, 160f, 328f)
                lineTo(160f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 160f)
                lineTo(573f, 160f)
                lineTo(573f, 220f)
                lineTo(513f, 220f)
                lineTo(513f, 328f)
                quadTo(513f, 376f, 488.5f, 416f)
                quadTo(464f, 456f, 422f, 479f)
                quadTo(464f, 502f, 488.5f, 543f)
                quadTo(513f, 584f, 513f, 632f)
                lineTo(513f, 740f)
                lineTo(573f, 740f)
                lineTo(573f, 800f)
                lineTo(100f, 800f)
                close()
                moveTo(762f, 800f)
                lineTo(762f, 274f)
                lineTo(705f, 331f)
                lineTo(663f, 289f)
                lineTo(792f, 160f)
                lineTo(920f, 289f)
                lineTo(878f, 331f)
                lineTo(822f, 275f)
                lineTo(822f, 800f)
                lineTo(762f, 800f)
                close()
            }
        }.build()
        return _HourglassArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassArrowUp: ImageVector? = null
