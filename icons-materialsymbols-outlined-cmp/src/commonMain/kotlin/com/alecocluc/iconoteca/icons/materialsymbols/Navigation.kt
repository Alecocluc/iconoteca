package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Navigation: ImageVector
    get() {
        if (_Navigation != null) {
            return _Navigation!!
        }
        _Navigation = ImageVector.Builder(
            name = "Navigation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 840f)
                lineTo(160f, 810f)
                lineTo(480f, 80f)
                lineTo(800f, 810f)
                lineTo(770f, 840f)
                lineTo(480f, 708f)
                lineTo(190f, 840f)
                close()
                moveTo(258f, 742f)
                lineTo(480f, 644f)
                lineTo(702f, 742f)
                lineTo(480f, 228f)
                lineTo(258f, 742f)
                close()
                moveTo(480f, 644f)
                close()
            }
        }.build()
        return _Navigation!!
    }

@Suppress("ObjectPropertyName")
private var _Navigation: ImageVector? = null
