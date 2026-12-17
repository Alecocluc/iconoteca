package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DataObject: ImageVector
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
                lineTo(740f, 490f)
                lineTo(820f, 490f)
                lineTo(820f, 470f)
                lineTo(740f, 470f)
                lineTo(740f, 220f)
                lineTo(570f, 220f)
                lineTo(570f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 414f)
                lineTo(880f, 414f)
                lineTo(880f, 546f)
                lineTo(800f, 546f)
                lineTo(800f, 800f)
                lineTo(570f, 800f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 546f)
                lineTo(80f, 546f)
                lineTo(80f, 414f)
                lineTo(160f, 414f)
                lineTo(160f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 470f)
                lineTo(140f, 470f)
                lineTo(140f, 490f)
                lineTo(220f, 490f)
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
