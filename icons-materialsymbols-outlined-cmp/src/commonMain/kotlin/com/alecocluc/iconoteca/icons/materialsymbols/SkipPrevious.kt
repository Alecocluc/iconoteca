package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SkipPrevious: ImageVector
    get() {
        if (_SkipPrevious != null) {
            return _SkipPrevious!!
        }
        _SkipPrevious = ImageVector.Builder(
            name = "SkipPrevious",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 720f)
                lineTo(220f, 240f)
                lineTo(280f, 240f)
                lineTo(280f, 720f)
                lineTo(220f, 720f)
                close()
                moveTo(740f, 720f)
                lineTo(394f, 480f)
                lineTo(740f, 240f)
                lineTo(740f, 720f)
                close()
                moveTo(680f, 480f)
                close()
                moveTo(680f, 605f)
                lineTo(680f, 355f)
                lineTo(499f, 480f)
                lineTo(680f, 605f)
                close()
            }
        }.build()
        return _SkipPrevious!!
    }

@Suppress("ObjectPropertyName")
private var _SkipPrevious: ImageVector? = null
