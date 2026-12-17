package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SystemUpdateAlt: ImageVector
    get() {
        if (_SystemUpdateAlt != null) {
            return _SystemUpdateAlt!!
        }
        _SystemUpdateAlt = ImageVector.Builder(
            name = "SystemUpdateAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(570f, 220f)
                lineTo(570f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(480f, 615f)
                lineTo(280f, 415f)
                lineTo(323f, 372f)
                lineTo(450f, 499f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 499f)
                lineTo(637f, 372f)
                lineTo(680f, 415f)
                lineTo(480f, 615f)
                close()
            }
        }.build()
        return _SystemUpdateAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SystemUpdateAlt: ImageVector? = null
