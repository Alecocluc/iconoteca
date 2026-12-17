package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Lan: ImageVector
    get() {
        if (_Lan != null) {
            return _Lan!!
        }
        _Lan = ImageVector.Builder(
            name = "Lan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 610f)
                lineTo(240f, 610f)
                lineTo(240f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 350f)
                lineTo(330f, 350f)
                lineTo(330f, 80f)
                lineTo(630f, 80f)
                lineTo(630f, 350f)
                lineTo(510f, 350f)
                lineTo(510f, 450f)
                lineTo(720f, 450f)
                lineTo(720f, 610f)
                lineTo(840f, 610f)
                lineTo(840f, 880f)
                lineTo(540f, 880f)
                lineTo(540f, 610f)
                lineTo(660f, 610f)
                lineTo(660f, 510f)
                lineTo(300f, 510f)
                lineTo(300f, 610f)
                lineTo(420f, 610f)
                lineTo(420f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(390f, 290f)
                lineTo(570f, 290f)
                lineTo(570f, 140f)
                lineTo(390f, 140f)
                lineTo(390f, 290f)
                close()
                moveTo(180f, 820f)
                lineTo(360f, 820f)
                lineTo(360f, 670f)
                lineTo(180f, 670f)
                lineTo(180f, 820f)
                close()
                moveTo(600f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 670f)
                lineTo(600f, 670f)
                lineTo(600f, 820f)
                close()
                moveTo(480f, 290f)
                close()
                moveTo(360f, 670f)
                close()
                moveTo(600f, 670f)
                close()
            }
        }.build()
        return _Lan!!
    }

@Suppress("ObjectPropertyName")
private var _Lan: ImageVector? = null
