package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HandPackage: ImageVector
    get() {
        if (_HandPackage != null) {
            return _HandPackage!!
        }
        _HandPackage = ImageVector.Builder(
            name = "HandPackage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 451f)
                lineTo(280f, 79f)
                lineTo(620f, 79f)
                lineTo(620f, 451f)
                lineTo(280f, 451f)
                close()
                moveTo(680f, 451f)
                lineTo(680f, 79f)
                lineTo(880f, 79f)
                lineTo(880f, 451f)
                lineTo(680f, 451f)
                close()
                moveTo(310f, 840f)
                lineTo(310f, 511f)
                lineTo(628f, 511f)
                quadTo(643f, 511f, 653f, 519.5f)
                quadTo(663f, 528f, 667f, 539f)
                quadTo(672f, 550f, 668.5f, 563f)
                quadTo(665f, 576f, 654f, 585f)
                lineTo(597f, 632f)
                lineTo(430f, 632f)
                lineTo(430f, 692f)
                lineTo(621f, 692f)
                lineTo(727f, 603f)
                quadTo(745f, 589f, 766.5f, 582.5f)
                quadTo(788f, 576f, 809f, 578f)
                quadTo(831f, 580f, 851.5f, 589.5f)
                quadTo(872f, 599f, 889f, 616f)
                lineTo(635f, 840f)
                lineTo(310f, 840f)
                close()
                moveTo(80f, 881f)
                lineTo(80f, 511f)
                lineTo(250f, 511f)
                lineTo(250f, 881f)
                lineTo(80f, 881f)
                close()
            }
        }.build()
        return _HandPackage!!
    }

@Suppress("ObjectPropertyName")
private var _HandPackage: ImageVector? = null
