package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddColumnLeft: ImageVector
    get() {
        if (_AddColumnLeft != null) {
            return _AddColumnLeft!!
        }
        _AddColumnLeft = ImageVector.Builder(
            name = "AddColumnLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 780f)
                lineTo(820f, 180f)
                lineTo(551f, 180f)
                lineTo(551f, 780f)
                lineTo(820f, 780f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 690f)
                lineTo(220f, 690f)
                lineTo(220f, 780f)
                lineTo(491f, 780f)
                lineTo(491f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 270f)
                lineTo(160f, 270f)
                lineTo(160f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(491f, 480f)
                close()
                moveTo(551f, 480f)
                lineTo(491f, 480f)
                lineTo(551f, 480f)
                close()
                moveTo(551f, 480f)
                close()
                moveTo(160f, 590f)
                lineTo(160f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(160f, 450f)
                lineTo(160f, 370f)
                lineTo(220f, 370f)
                lineTo(220f, 450f)
                lineTo(300f, 450f)
                lineTo(300f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 590f)
                lineTo(160f, 590f)
                close()
            }
        }.build()
        return _AddColumnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AddColumnLeft: ImageVector? = null
