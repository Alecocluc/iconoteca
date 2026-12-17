package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PersonalPlaces: ImageVector
    get() {
        if (_PersonalPlaces != null) {
            return _PersonalPlaces!!
        }
        _PersonalPlaces = ImageVector.Builder(
            name = "PersonalPlaces",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                lineTo(240f, 160f)
                lineTo(640f, 160f)
                quadTo(651f, 160f, 661f, 166f)
                quadTo(671f, 172f, 678f, 182f)
                lineTo(800f, 352f)
                lineTo(678f, 522f)
                quadTo(671f, 532f, 661f, 538f)
                quadTo(651f, 544f, 640f, 544f)
                lineTo(300f, 544f)
                lineTo(300f, 840f)
                lineTo(240f, 840f)
                close()
                moveTo(300f, 484f)
                lineTo(631f, 484f)
                lineTo(726f, 352f)
                lineTo(631f, 220f)
                lineTo(300f, 220f)
                lineTo(300f, 484f)
                close()
                moveTo(300f, 484f)
                lineTo(300f, 220f)
                lineTo(300f, 484f)
                close()
            }
        }.build()
        return _PersonalPlaces!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalPlaces: ImageVector? = null
