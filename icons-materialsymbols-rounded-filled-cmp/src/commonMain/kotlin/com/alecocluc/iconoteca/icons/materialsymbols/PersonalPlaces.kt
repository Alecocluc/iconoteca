package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonalPlaces: ImageVector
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
                moveTo(240f, 810f)
                lineTo(240f, 220f)
                quadTo(240f, 195f, 257.5f, 177.5f)
                quadTo(275f, 160f, 300f, 160f)
                lineTo(631f, 160f)
                quadTo(645f, 160f, 658.5f, 166.5f)
                quadTo(672f, 173f, 680f, 185f)
                lineTo(775f, 317f)
                quadTo(786f, 333f, 786f, 352f)
                quadTo(786f, 371f, 775f, 387f)
                lineTo(680f, 519f)
                quadTo(672f, 531f, 658.5f, 537.5f)
                quadTo(645f, 544f, 631f, 544f)
                lineTo(300f, 544f)
                lineTo(300f, 810f)
                quadTo(300f, 823f, 291.5f, 831.5f)
                quadTo(283f, 840f, 270f, 840f)
                quadTo(257f, 840f, 248.5f, 831.5f)
                quadTo(240f, 823f, 240f, 810f)
                close()
            }
        }.build()
        return _PersonalPlaces!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalPlaces: ImageVector? = null
