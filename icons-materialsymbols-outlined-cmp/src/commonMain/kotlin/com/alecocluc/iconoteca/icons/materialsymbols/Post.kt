package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Post: ImageVector
    get() {
        if (_Post != null) {
            return _Post!!
        }
        _Post = ImageVector.Builder(
            name = "Post",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(760f, 697f)
                lineTo(200f, 697f)
                lineTo(200f, 775f)
                lineTo(760f, 775f)
                lineTo(760f, 697f)
                close()
                moveTo(200f, 656f)
                lineTo(760f, 656f)
                lineTo(760f, 578f)
                lineTo(200f, 578f)
                lineTo(200f, 656f)
                close()
                moveTo(200f, 527f)
                lineTo(760f, 527f)
                lineTo(760f, 200f)
                lineTo(200f, 200f)
                lineTo(200f, 527f)
                close()
                moveTo(200f, 697f)
                lineTo(200f, 775f)
                lineTo(200f, 697f)
                close()
                moveTo(200f, 656f)
                lineTo(200f, 578f)
                lineTo(200f, 656f)
                close()
                moveTo(200f, 527f)
                lineTo(200f, 200f)
                lineTo(200f, 527f)
                close()
                moveTo(200f, 578f)
                lineTo(200f, 527f)
                lineTo(200f, 578f)
                close()
                moveTo(200f, 697f)
                lineTo(200f, 656f)
                lineTo(200f, 697f)
                close()
            }
        }.build()
        return _Post!!
    }

@Suppress("ObjectPropertyName")
private var _Post: ImageVector? = null
