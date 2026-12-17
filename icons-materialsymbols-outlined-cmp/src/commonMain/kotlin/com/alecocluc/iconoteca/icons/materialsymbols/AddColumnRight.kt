package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddColumnRight: ImageVector
    get() {
        if (_AddColumnRight != null) {
            return _AddColumnRight!!
        }
        _AddColumnRight = ImageVector.Builder(
            name = "AddColumnRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 180f)
                lineTo(140f, 780f)
                lineTo(409f, 780f)
                lineTo(409f, 180f)
                lineTo(140f, 180f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 270f)
                lineTo(740f, 270f)
                lineTo(740f, 180f)
                lineTo(469f, 180f)
                lineTo(469f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 690f)
                lineTo(800f, 690f)
                lineTo(800f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(469f, 480f)
                close()
                moveTo(409f, 480f)
                lineTo(469f, 480f)
                lineTo(409f, 480f)
                close()
                moveTo(409f, 480f)
                close()
                moveTo(740f, 590f)
                lineTo(740f, 510f)
                lineTo(660f, 510f)
                lineTo(660f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 370f)
                lineTo(800f, 370f)
                lineTo(800f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(800f, 510f)
                lineTo(800f, 590f)
                lineTo(740f, 590f)
                close()
            }
        }.build()
        return _AddColumnRight!!
    }

@Suppress("ObjectPropertyName")
private var _AddColumnRight: ImageVector? = null
