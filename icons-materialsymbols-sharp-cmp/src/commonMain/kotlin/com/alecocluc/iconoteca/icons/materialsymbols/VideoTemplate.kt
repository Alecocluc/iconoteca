package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.VideoTemplate: ImageVector
    get() {
        if (_VideoTemplate != null) {
            return _VideoTemplate!!
        }
        _VideoTemplate = ImageVector.Builder(
            name = "VideoTemplate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 920f)
                lineTo(120f, 775f)
                lineTo(180f, 775f)
                lineTo(180f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 775f)
                lineTo(840f, 775f)
                lineTo(840f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(80f, 715f)
                lineTo(80f, 245f)
                lineTo(880f, 245f)
                lineTo(880f, 715f)
                lineTo(80f, 715f)
                close()
                moveTo(409f, 583f)
                lineTo(582f, 480f)
                lineTo(409f, 376f)
                lineTo(409f, 583f)
                close()
                moveTo(120f, 185f)
                lineTo(120f, 40f)
                lineTo(840f, 40f)
                lineTo(840f, 185f)
                lineTo(780f, 185f)
                lineTo(780f, 100f)
                lineTo(180f, 100f)
                lineTo(180f, 185f)
                lineTo(120f, 185f)
                close()
                moveTo(140f, 655f)
                lineTo(820f, 655f)
                lineTo(820f, 305f)
                lineTo(140f, 305f)
                lineTo(140f, 655f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _VideoTemplate!!
    }

@Suppress("ObjectPropertyName")
private var _VideoTemplate: ImageVector? = null
