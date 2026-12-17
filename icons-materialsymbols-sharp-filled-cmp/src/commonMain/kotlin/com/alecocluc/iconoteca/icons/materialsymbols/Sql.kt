package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Sql: ImageVector
    get() {
        if (_Sql != null) {
            return _Sql!!
        }
        _Sql = ImageVector.Builder(
            name = "Sql",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 603f)
                lineTo(120f, 537f)
                lineTo(170f, 537f)
                lineTo(170f, 553f)
                lineTo(270f, 553f)
                lineTo(270f, 497f)
                lineTo(120f, 497f)
                lineTo(120f, 357f)
                lineTo(320f, 357f)
                lineTo(320f, 424f)
                lineTo(270f, 424f)
                lineTo(270f, 407f)
                lineTo(170f, 407f)
                lineTo(170f, 464f)
                lineTo(320f, 464f)
                lineTo(320f, 603f)
                lineTo(120f, 603f)
                close()
                moveTo(475f, 668f)
                lineTo(475f, 603f)
                lineTo(400f, 603f)
                lineTo(400f, 357f)
                lineTo(600f, 357f)
                lineTo(600f, 603f)
                lineTo(525f, 603f)
                lineTo(525f, 668f)
                lineTo(475f, 668f)
                close()
                moveTo(450f, 553f)
                lineTo(550f, 553f)
                lineTo(550f, 407f)
                lineTo(450f, 407f)
                lineTo(450f, 553f)
                close()
                moveTo(680f, 603f)
                lineTo(680f, 357f)
                lineTo(730f, 357f)
                lineTo(730f, 553f)
                lineTo(841f, 553f)
                lineTo(841f, 603f)
                lineTo(680f, 603f)
                close()
            }
        }.build()
        return _Sql!!
    }

@Suppress("ObjectPropertyName")
private var _Sql: ImageVector? = null
