package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 720f)
                lineTo(104f, 240f)
                lineTo(450f, 480f)
                lineTo(104f, 720f)
                close()
                moveTo(511f, 720f)
                lineTo(511f, 240f)
                lineTo(857f, 480f)
                lineTo(511f, 720f)
                close()
                moveTo(164f, 480f)
                close()
                moveTo(571f, 480f)
                close()
                moveTo(164f, 605f)
                lineTo(345f, 480f)
                lineTo(164f, 355f)
                lineTo(164f, 605f)
                close()
                moveTo(571f, 605f)
                lineTo(752f, 480f)
                lineTo(571f, 355f)
                lineTo(571f, 605f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
