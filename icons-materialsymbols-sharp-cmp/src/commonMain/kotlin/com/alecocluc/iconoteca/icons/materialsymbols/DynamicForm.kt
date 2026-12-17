package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DynamicForm: ImageVector
    get() {
        if (_DynamicForm != null) {
            return _DynamicForm!!
        }
        _DynamicForm = ImageVector.Builder(
            name = "DynamicForm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 450f)
                lineTo(80f, 160f)
                lineTo(540f, 160f)
                lineTo(540f, 450f)
                lineTo(80f, 450f)
                close()
                moveTo(140f, 390f)
                lineTo(480f, 390f)
                lineTo(480f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 510f)
                lineTo(620f, 510f)
                lineTo(620f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(560f, 740f)
                lineTo(560f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                close()
                moveTo(680f, 800f)
                lineTo(680f, 450f)
                lineTo(600f, 450f)
                lineTo(600f, 160f)
                lineTo(880f, 160f)
                lineTo(800f, 380f)
                lineTo(880f, 380f)
                lineTo(680f, 800f)
                close()
                moveTo(195f, 685f)
                lineTo(255f, 685f)
                lineTo(255f, 625f)
                lineTo(195f, 625f)
                lineTo(195f, 685f)
                close()
                moveTo(195f, 335f)
                lineTo(255f, 335f)
                lineTo(255f, 275f)
                lineTo(195f, 275f)
                lineTo(195f, 335f)
                close()
                moveTo(140f, 390f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _DynamicForm!!
    }

@Suppress("ObjectPropertyName")
private var _DynamicForm: ImageVector? = null
