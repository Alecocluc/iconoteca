package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Password2Off: ImageVector
    get() {
        if (_Password2Off != null) {
            return _Password2Off!!
        }
        _Password2Off = ImageVector.Builder(
            name = "Password2Off",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(151.76f, 506f)
                quadTo(105f, 506f, 72.5f, 473.26f)
                quadTo(40f, 440.53f, 40f, 393.76f)
                quadTo(40f, 347f, 72.74f, 314.5f)
                quadTo(105.47f, 282f, 152.24f, 282f)
                quadTo(199f, 282f, 231.5f, 314.74f)
                quadTo(264f, 347.47f, 264f, 394.24f)
                quadTo(264f, 441f, 231.26f, 473.5f)
                quadTo(198.53f, 506f, 151.76f, 506f)
                close()
                moveTo(728.5f, 472.62f)
                quadTo(696f, 440.25f, 696f, 394f)
                quadTo(696f, 346.92f, 728.74f, 313.96f)
                quadTo(761.47f, 281f, 808.24f, 281f)
                quadTo(855f, 281f, 887.5f, 313.96f)
                quadTo(920f, 346.92f, 920f, 394f)
                quadTo(920f, 440.25f, 887.26f, 472.62f)
                quadTo(854.53f, 505f, 807.76f, 505f)
                quadTo(761f, 505f, 728.5f, 472.62f)
                close()
                moveTo(556f, 475f)
                lineTo(398f, 317f)
                quadTo(413f, 300f, 434.5f, 290.5f)
                quadTo(456f, 281f, 480f, 281f)
                quadTo(526.67f, 281f, 559.33f, 313.96f)
                quadTo(592f, 346.92f, 592f, 394f)
                quadTo(592f, 418f, 582.5f, 439f)
                quadTo(573f, 460f, 556f, 475f)
                close()
                moveTo(814f, 904f)
                lineTo(670f, 760f)
                lineTo(80f, 760f)
                lineTo(80f, 700f)
                lineTo(610f, 700f)
                lineTo(63f, 153f)
                lineTo(106f, 110f)
                lineTo(857f, 861f)
                lineTo(814f, 904f)
                close()
            }
        }.build()
        return _Password2Off!!
    }

@Suppress("ObjectPropertyName")
private var _Password2Off: ImageVector? = null
