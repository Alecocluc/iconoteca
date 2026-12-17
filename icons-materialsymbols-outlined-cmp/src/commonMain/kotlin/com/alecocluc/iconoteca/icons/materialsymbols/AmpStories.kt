package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AmpStories: ImageVector
    get() {
        if (_AmpStories != null) {
            return _AmpStories!!
        }
        _AmpStories = ImageVector.Builder(
            name = "AmpStories",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 800f)
                lineTo(280f, 160f)
                lineTo(680f, 160f)
                lineTo(680f, 800f)
                lineTo(280f, 800f)
                close()
                moveTo(120f, 720f)
                lineTo(120f, 240f)
                lineTo(180f, 240f)
                lineTo(180f, 720f)
                lineTo(120f, 720f)
                close()
                moveTo(780f, 720f)
                lineTo(780f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 720f)
                lineTo(780f, 720f)
                close()
                moveTo(340f, 740f)
                lineTo(620f, 740f)
                lineTo(620f, 220f)
                lineTo(340f, 220f)
                lineTo(340f, 740f)
                close()
                moveTo(340f, 740f)
                lineTo(340f, 220f)
                lineTo(340f, 740f)
                close()
            }
        }.build()
        return _AmpStories!!
    }

@Suppress("ObjectPropertyName")
private var _AmpStories: ImageVector? = null
