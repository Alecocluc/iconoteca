package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardBackspace: ImageVector
    get() {
        if (_KeyboardBackspace != null) {
            return _KeyboardBackspace!!
        }
        _KeyboardBackspace = ImageVector.Builder(
            name = "KeyboardBackspace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 509f)
                lineTo(381f, 654f)
                quadTo(390f, 663f, 389.5f, 675f)
                quadTo(389f, 687f, 380f, 696f)
                quadTo(371f, 705f, 358.5f, 705f)
                quadTo(346f, 705f, 337f, 696f)
                lineTo(141f, 500f)
                quadTo(136f, 495f, 134f, 490f)
                quadTo(132f, 485f, 132f, 479f)
                quadTo(132f, 473f, 134f, 468f)
                quadTo(136f, 463f, 141f, 458f)
                lineTo(338f, 261f)
                quadTo(347f, 252f, 359.5f, 252f)
                quadTo(372f, 252f, 381f, 261f)
                quadTo(390f, 270f, 390f, 282.5f)
                quadTo(390f, 295f, 381f, 304f)
                lineTo(236f, 449f)
                lineTo(810f, 449f)
                quadTo(823f, 449f, 831.5f, 457.5f)
                quadTo(840f, 466f, 840f, 479f)
                quadTo(840f, 492f, 831.5f, 500.5f)
                quadTo(823f, 509f, 810f, 509f)
                lineTo(236f, 509f)
                close()
            }
        }.build()
        return _KeyboardBackspace!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardBackspace: ImageVector? = null
