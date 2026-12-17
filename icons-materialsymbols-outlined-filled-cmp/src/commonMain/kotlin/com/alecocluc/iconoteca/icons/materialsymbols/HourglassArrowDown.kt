package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HourglassArrowDown: ImageVector
    get() {
        if (_HourglassArrowDown != null) {
            return _HourglassArrowDown!!
        }
        _HourglassArrowDown = ImageVector.Builder(
            name = "HourglassArrowDown",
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
                moveTo(792f, 800f)
                lineTo(663f, 671f)
                lineTo(705f, 629f)
                lineTo(761f, 685f)
                lineTo(761f, 160f)
                lineTo(821f, 160f)
                lineTo(821f, 686f)
                lineTo(878f, 629f)
                lineTo(920f, 671f)
                lineTo(792f, 800f)
                close()
            }
        }.build()
        return _HourglassArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassArrowDown: ImageVector? = null
