package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Dashboard2: ImageVector
    get() {
        if (_Dashboard2 != null) {
            return _Dashboard2!!
        }
        _Dashboard2 = ImageVector.Builder(
            name = "Dashboard2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 800f)
                lineTo(570f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 800f)
                lineTo(570f, 800f)
                close()
                moveTo(450f, 450f)
                lineTo(450f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 450f)
                lineTo(450f, 450f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(80f, 450f)
                lineTo(80f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 450f)
                lineTo(80f, 450f)
                close()
                moveTo(510f, 390f)
                lineTo(820f, 390f)
                lineTo(820f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 390f)
                close()
                moveTo(140f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                close()
                moveTo(630f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 570f)
                lineTo(630f, 570f)
                lineTo(630f, 740f)
                close()
                moveTo(140f, 390f)
                lineTo(330f, 390f)
                lineTo(330f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                close()
                moveTo(510f, 390f)
                close()
                moveTo(450f, 570f)
                close()
                moveTo(630f, 570f)
                close()
                moveTo(330f, 390f)
                close()
            }
        }.build()
        return _Dashboard2!!
    }

@Suppress("ObjectPropertyName")
private var _Dashboard2: ImageVector? = null
