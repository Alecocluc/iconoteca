package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DeleteForever: ImageVector
    get() {
        if (_DeleteForever != null) {
            return _DeleteForever!!
        }
        _DeleteForever = ImageVector.Builder(
            name = "DeleteForever",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(361f, 661f)
                lineTo(480f, 540f)
                lineTo(600f, 661f)
                lineTo(647f, 613f)
                lineTo(528f, 492f)
                lineTo(647f, 371f)
                lineTo(600f, 323f)
                lineTo(480f, 444f)
                lineTo(361f, 323f)
                lineTo(313f, 371f)
                lineTo(433f, 492f)
                lineTo(313f, 613f)
                lineTo(361f, 661f)
                close()
                moveTo(201f, 840f)
                lineTo(201f, 210f)
                lineTo(160f, 210f)
                lineTo(160f, 150f)
                lineTo(348f, 150f)
                lineTo(348f, 120f)
                lineTo(612f, 120f)
                lineTo(612f, 150f)
                lineTo(800f, 150f)
                lineTo(800f, 210f)
                lineTo(759f, 210f)
                lineTo(759f, 840f)
                lineTo(201f, 840f)
                close()
                moveTo(261f, 780f)
                lineTo(699f, 780f)
                lineTo(699f, 210f)
                lineTo(261f, 210f)
                lineTo(261f, 780f)
                close()
                moveTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(261f, 210f)
                close()
            }
        }.build()
        return _DeleteForever!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteForever: ImageVector? = null
