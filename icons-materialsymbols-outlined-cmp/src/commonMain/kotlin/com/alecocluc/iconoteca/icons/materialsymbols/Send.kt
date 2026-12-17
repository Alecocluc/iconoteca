package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Send: ImageVector
    get() {
        if (_Send != null) {
            return _Send!!
        }
        _Send = ImageVector.Builder(
            name = "Send",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(880f, 480f)
                lineTo(120f, 800f)
                close()
                moveTo(180f, 707f)
                lineTo(724f, 480f)
                lineTo(180f, 250f)
                lineTo(180f, 418f)
                lineTo(422f, 480f)
                lineTo(180f, 540f)
                lineTo(180f, 707f)
                close()
                moveTo(180f, 707f)
                lineTo(180f, 250f)
                lineTo(180f, 707f)
                close()
            }
        }.build()
        return _Send!!
    }

@Suppress("ObjectPropertyName")
private var _Send: ImageVector? = null
