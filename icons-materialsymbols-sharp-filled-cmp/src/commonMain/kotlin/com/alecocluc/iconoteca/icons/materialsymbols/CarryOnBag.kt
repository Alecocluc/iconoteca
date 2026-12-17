package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CarryOnBag: ImageVector
    get() {
        if (_CarryOnBag != null) {
            return _CarryOnBag!!
        }
        _CarryOnBag = ImageVector.Builder(
            name = "CarryOnBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(583.5f, 849.62f)
                quadTo(563f, 829.24f, 563f, 800.12f)
                quadTo(563f, 771f, 583.38f, 750.5f)
                quadTo(603.76f, 730f, 632.88f, 730f)
                quadTo(662f, 730f, 682.5f, 750.38f)
                quadTo(703f, 770.76f, 703f, 799.88f)
                quadTo(703f, 829f, 682.62f, 849.5f)
                quadTo(662.24f, 870f, 633.12f, 870f)
                quadTo(604f, 870f, 583.5f, 849.62f)
                close()
                moveTo(232f, 825f)
                lineTo(232f, 296f)
                lineTo(338f, 296f)
                lineTo(338f, 825f)
                lineTo(232f, 825f)
                close()
                moveTo(368f, 825f)
                lineTo(368f, 296f)
                lineTo(573f, 296f)
                lineTo(573f, 140f)
                lineTo(489f, 140f)
                lineTo(489f, 80f)
                lineTo(633f, 80f)
                lineTo(633f, 680f)
                quadTo(583f, 680f, 548f, 715f)
                quadTo(513f, 750f, 513f, 800f)
                lineTo(513f, 812.5f)
                quadTo(513f, 819f, 515f, 825f)
                lineTo(368f, 825f)
                close()
            }
        }.build()
        return _CarryOnBag!!
    }

@Suppress("ObjectPropertyName")
private var _CarryOnBag: ImageVector? = null
