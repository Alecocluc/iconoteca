package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DataObject: ImageVector
    get() {
        if (_DataObject != null) {
            return _DataObject!!
        }
        _DataObject = ImageVector.Builder(
            name = "DataObject",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 800f)
                lineTo(570f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 495f)
                lineTo(820f, 495f)
                lineTo(820f, 465f)
                lineTo(740f, 465f)
                lineTo(740f, 220f)
                lineTo(570f, 220f)
                lineTo(570f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 409f)
                lineTo(880f, 409f)
                lineTo(880f, 551f)
                lineTo(800f, 551f)
                lineTo(800f, 800f)
                lineTo(570f, 800f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 551f)
                lineTo(80f, 551f)
                lineTo(80f, 409f)
                lineTo(160f, 409f)
                lineTo(160f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 465f)
                lineTo(140f, 465f)
                lineTo(140f, 495f)
                lineTo(220f, 495f)
                lineTo(220f, 740f)
                lineTo(390f, 740f)
                lineTo(390f, 800f)
                lineTo(160f, 800f)
                close()
            }
        }.build()
        return _DataObject!!
    }

@Suppress("ObjectPropertyName")
private var _DataObject: ImageVector? = null
