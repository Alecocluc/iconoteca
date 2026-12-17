package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddChart: ImageVector
    get() {
        if (_AddChart != null) {
            return _AddChart!!
        }
        _AddChart = ImageVector.Builder(
            name = "AddChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(284f, 683f)
                lineTo(344f, 683f)
                lineTo(344f, 408f)
                lineTo(284f, 408f)
                lineTo(284f, 683f)
                close()
                moveTo(450f, 683f)
                lineTo(510f, 683f)
                lineTo(510f, 277f)
                lineTo(450f, 277f)
                lineTo(450f, 683f)
                close()
                moveTo(616f, 683f)
                lineTo(676f, 683f)
                lineTo(676f, 535f)
                lineTo(616f, 535f)
                lineTo(616f, 683f)
                close()
                moveTo(693f, 355f)
                lineTo(693f, 268f)
                lineTo(605f, 268f)
                lineTo(605f, 208f)
                lineTo(693f, 208f)
                lineTo(693f, 120f)
                lineTo(753f, 120f)
                lineTo(753f, 208f)
                lineTo(840f, 208f)
                lineTo(840f, 268f)
                lineTo(753f, 268f)
                lineTo(753f, 355f)
                lineTo(693f, 355f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(575f, 120f)
                lineTo(575f, 325f)
                quadTo(575f, 349.75f, 592.63f, 367.37f)
                quadTo(610.25f, 385f, 635f, 385f)
                lineTo(840f, 385f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _AddChart!!
    }

@Suppress("ObjectPropertyName")
private var _AddChart: ImageVector? = null
