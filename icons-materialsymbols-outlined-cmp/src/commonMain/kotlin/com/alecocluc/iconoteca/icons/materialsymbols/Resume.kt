package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Resume: ImageVector
    get() {
        if (_Resume != null) {
            return _Resume!!
        }
        _Resume = ImageVector.Builder(
            name = "Resume",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(240f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(414f, 720f)
                lineTo(799f, 480f)
                lineTo(414f, 240f)
                lineTo(414f, 720f)
                close()
                moveTo(474f, 605f)
                lineTo(474f, 355f)
                lineTo(675f, 480f)
                lineTo(474f, 605f)
                close()
                moveTo(474f, 480f)
                close()
            }
        }.build()
        return _Resume!!
    }

@Suppress("ObjectPropertyName")
private var _Resume: ImageVector? = null
