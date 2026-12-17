package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                lineTo(200f, 160f)
                lineTo(543f, 160f)
                lineTo(562f, 246f)
                lineTo(800f, 246f)
                lineTo(800f, 616f)
                lineTo(544f, 616f)
                lineTo(525.07f, 531f)
                lineTo(260f, 531f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(500f, 388f)
                close()
                moveTo(595f, 556f)
                lineTo(740f, 556f)
                lineTo(740f, 306f)
                lineTo(511f, 306f)
                lineTo(492f, 220f)
                lineTo(260f, 220f)
                lineTo(260f, 471f)
                lineTo(576f, 471f)
                lineTo(595f, 556f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
