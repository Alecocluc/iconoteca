package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddRoad: ImageVector
    get() {
        if (_AddRoad != null) {
            return _AddRoad!!
        }
        _AddRoad = ImageVector.Builder(
            name = "AddRoad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 920f)
                lineTo(740f, 800f)
                lineTo(620f, 800f)
                lineTo(620f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 620f)
                lineTo(800f, 620f)
                lineTo(800f, 740f)
                lineTo(920f, 740f)
                lineTo(920f, 800f)
                lineTo(800f, 800f)
                lineTo(800f, 920f)
                lineTo(740f, 920f)
                close()
                moveTo(740f, 521f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 521f)
                lineTo(740f, 521f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(450f, 307f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 307f)
                lineTo(450f, 307f)
                close()
                moveTo(450f, 553f)
                lineTo(450f, 406f)
                lineTo(510f, 406f)
                lineTo(510f, 553f)
                lineTo(450f, 553f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 652f)
                lineTo(510f, 652f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
            }
        }.build()
        return _AddRoad!!
    }

@Suppress("ObjectPropertyName")
private var _AddRoad: ImageVector? = null
