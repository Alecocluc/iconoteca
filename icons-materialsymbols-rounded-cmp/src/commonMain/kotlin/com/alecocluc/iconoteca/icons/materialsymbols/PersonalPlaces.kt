package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PersonalPlaces: ImageVector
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
                quadTo(240f, 195.25f, 257.63f, 177.62f)
                quadTo(275.25f, 160f, 300f, 160f)
                lineTo(631f, 160f)
                quadTo(645f, 160f, 658.5f, 166.5f)
                quadTo(672f, 173f, 680f, 185f)
                lineTo(775f, 317f)
                quadTo(786f, 332.97f, 786f, 351.99f)
                quadTo(786f, 371f, 775f, 387f)
                lineTo(680f, 519f)
                quadTo(672f, 531f, 658.5f, 537.5f)
                quadTo(645f, 544f, 631f, 544f)
                lineTo(300f, 544f)
                lineTo(300f, 810f)
                quadTo(300f, 822.75f, 291.32f, 831.37f)
                quadTo(282.65f, 840f, 269.82f, 840f)
                quadTo(257f, 840f, 248.5f, 831.37f)
                quadTo(240f, 822.75f, 240f, 810f)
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
