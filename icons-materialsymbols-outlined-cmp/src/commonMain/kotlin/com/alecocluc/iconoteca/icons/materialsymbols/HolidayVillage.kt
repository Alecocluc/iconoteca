package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HolidayVillage: ImageVector
    get() {
        if (_HolidayVillage != null) {
            return _HolidayVillage!!
        }
        _HolidayVillage = ImageVector.Builder(
            name = "HolidayVillage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 400f)
                lineTo(320f, 160f)
                lineTo(560f, 400f)
                lineTo(560f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(290f, 740f)
                lineTo(290f, 620f)
                lineTo(350f, 620f)
                lineTo(350f, 740f)
                lineTo(500f, 740f)
                lineTo(500f, 425f)
                lineTo(320f, 245f)
                lineTo(140f, 425f)
                lineTo(140f, 740f)
                close()
                moveTo(290f, 510f)
                lineTo(290f, 450f)
                lineTo(350f, 450f)
                lineTo(350f, 510f)
                lineTo(290f, 510f)
                close()
                moveTo(660f, 800f)
                lineTo(660f, 367f)
                lineTo(453f, 160f)
                lineTo(546f, 160f)
                lineTo(720f, 334f)
                lineTo(720f, 800f)
                lineTo(660f, 800f)
                close()
                moveTo(820f, 800f)
                lineTo(820f, 301f)
                lineTo(679f, 160f)
                lineTo(772f, 160f)
                lineTo(880f, 268f)
                lineTo(880f, 800f)
                lineTo(820f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(500f, 740f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _HolidayVillage!!
    }

@Suppress("ObjectPropertyName")
private var _HolidayVillage: ImageVector? = null
