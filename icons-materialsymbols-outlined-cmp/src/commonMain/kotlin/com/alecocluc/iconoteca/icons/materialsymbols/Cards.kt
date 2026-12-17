package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Cards: ImageVector
    get() {
        if (_Cards != null) {
            return _Cards!!
        }
        _Cards = ImageVector.Builder(
            name = "Cards",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 460f)
                lineTo(220f, 219f)
                lineTo(461f, 219f)
                lineTo(461f, 460f)
                lineTo(220f, 460f)
                close()
                moveTo(220f, 741f)
                lineTo(220f, 500f)
                lineTo(461f, 500f)
                lineTo(461f, 741f)
                lineTo(220f, 741f)
                close()
                moveTo(500f, 460f)
                lineTo(500f, 219f)
                lineTo(741f, 219f)
                lineTo(741f, 460f)
                lineTo(500f, 460f)
                close()
                moveTo(500f, 741f)
                lineTo(500f, 500f)
                lineTo(741f, 500f)
                lineTo(741f, 741f)
                lineTo(500f, 741f)
                close()
                moveTo(280f, 400f)
                lineTo(401f, 400f)
                lineTo(401f, 279f)
                lineTo(280f, 279f)
                lineTo(280f, 400f)
                close()
                moveTo(560f, 400f)
                lineTo(681f, 400f)
                lineTo(681f, 279f)
                lineTo(560f, 279f)
                lineTo(560f, 400f)
                close()
                moveTo(280f, 681f)
                lineTo(401f, 681f)
                lineTo(401f, 560f)
                lineTo(280f, 560f)
                lineTo(280f, 681f)
                close()
                moveTo(560f, 681f)
                lineTo(681f, 681f)
                lineTo(681f, 560f)
                lineTo(560f, 560f)
                lineTo(560f, 681f)
                close()
                moveTo(401f, 400f)
                close()
                moveTo(560f, 400f)
                close()
                moveTo(560f, 560f)
                close()
                moveTo(401f, 560f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Cards!!
    }

@Suppress("ObjectPropertyName")
private var _Cards: ImageVector? = null
