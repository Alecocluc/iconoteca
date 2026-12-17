package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AddAd: ImageVector
    get() {
        if (_AddAd != null) {
            return _AddAd!!
        }
        _AddAd = ImageVector.Builder(
            name = "AddAd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(725f, 800f)
                lineTo(725f, 665f)
                lineTo(590f, 665f)
                lineTo(590f, 605f)
                lineTo(725f, 605f)
                lineTo(725f, 470f)
                lineTo(785f, 470f)
                lineTo(785f, 605f)
                lineTo(920f, 605f)
                lineTo(920f, 665f)
                lineTo(785f, 665f)
                lineTo(785f, 800f)
                lineTo(725f, 800f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 105f)
                lineTo(775f, 105f)
                lineTo(775f, 410f)
                lineTo(715f, 410f)
                lineTo(715f, 305f)
                lineTo(100f, 305f)
                lineTo(100f, 780f)
                lineTo(665f, 780f)
                lineTo(665f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(100f, 245f)
                lineTo(715f, 245f)
                lineTo(715f, 165f)
                lineTo(100f, 165f)
                lineTo(100f, 245f)
                close()
                moveTo(100f, 245f)
                lineTo(100f, 165f)
                lineTo(100f, 245f)
                close()
            }
        }.build()
        return _AddAd!!
    }

@Suppress("ObjectPropertyName")
private var _AddAd: ImageVector? = null
