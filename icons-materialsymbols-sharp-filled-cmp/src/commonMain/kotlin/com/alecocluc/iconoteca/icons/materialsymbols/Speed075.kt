package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Speed075: ImageVector
    get() {
        if (_Speed075 != null) {
            return _Speed075!!
        }
        _Speed075 = ImageVector.Builder(
            name = "Speed075",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 683f)
                lineTo(200f, 623f)
                lineTo(260f, 623f)
                lineTo(260f, 683f)
                lineTo(200f, 683f)
                close()
                moveTo(570f, 683f)
                lineTo(570f, 623f)
                lineTo(740f, 623f)
                lineTo(740f, 508f)
                lineTo(570f, 508f)
                lineTo(570f, 277f)
                lineTo(800f, 277f)
                lineTo(800f, 337f)
                lineTo(630f, 337f)
                lineTo(630f, 448f)
                lineTo(800f, 448f)
                lineTo(800f, 683f)
                lineTo(570f, 683f)
                close()
                moveTo(343f, 682f)
                lineTo(435f, 337f)
                lineTo(265f, 337f)
                lineTo(265f, 277f)
                lineTo(495f, 277f)
                lineTo(495f, 333f)
                lineTo(403f, 682f)
                lineTo(343f, 682f)
                close()
            }
        }.build()
        return _Speed075!!
    }

@Suppress("ObjectPropertyName")
private var _Speed075: ImageVector? = null
