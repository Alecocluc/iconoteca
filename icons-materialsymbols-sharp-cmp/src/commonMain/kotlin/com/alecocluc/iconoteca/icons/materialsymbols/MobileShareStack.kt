package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileShareStack: ImageVector
    get() {
        if (_MobileShareStack != null) {
            return _MobileShareStack!!
        }
        _MobileShareStack = ImageVector.Builder(
            name = "MobileShareStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 920f)
                lineTo(160f, 205f)
                lineTo(220f, 205f)
                lineTo(220f, 860f)
                lineTo(707f, 860f)
                lineTo(707f, 920f)
                lineTo(160f, 920f)
                close()
                moveTo(740f, 700f)
                lineTo(740f, 100f)
                lineTo(381f, 100f)
                lineTo(381f, 700f)
                lineTo(740f, 700f)
                close()
                moveTo(381f, 100f)
                lineTo(381f, 700f)
                lineTo(381f, 100f)
                close()
                moveTo(321f, 760f)
                lineTo(321f, 40f)
                lineTo(800f, 40f)
                lineTo(800f, 206f)
                lineTo(832f, 206f)
                lineTo(832f, 347f)
                lineTo(800f, 347f)
                lineTo(800f, 760f)
                lineTo(321f, 760f)
                close()
                moveTo(428f, 528f)
                lineTo(479f, 528f)
                lineTo(479f, 450f)
                lineTo(596f, 450f)
                lineTo(555f, 492f)
                lineTo(591f, 528f)
                lineTo(694f, 425f)
                lineTo(591f, 322f)
                lineTo(555f, 358f)
                lineTo(596f, 399f)
                lineTo(428f, 399f)
                lineTo(428f, 528f)
                close()
            }
        }.build()
        return _MobileShareStack!!
    }

@Suppress("ObjectPropertyName")
private var _MobileShareStack: ImageVector? = null
