package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Reviews: ImageVector
    get() {
        if (_Reviews != null) {
            return _Reviews!!
        }
        _Reviews = ImageVector.Builder(
            name = "Reviews",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(363f, 570f)
                lineTo(480f, 499f)
                lineTo(597f, 570f)
                lineTo(566f, 437f)
                lineTo(670f, 347f)
                lineTo(533f, 336f)
                lineTo(480f, 210f)
                lineTo(427f, 336f)
                lineTo(290f, 347f)
                lineTo(394f, 437f)
                lineTo(363f, 570f)
                close()
            }
        }.build()
        return _Reviews!!
    }

@Suppress("ObjectPropertyName")
private var _Reviews: ImageVector? = null
