package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Factory: ImageVector
    get() {
        if (_Factory != null) {
            return _Factory!!
        }
        _Factory = ImageVector.Builder(
            name = "Factory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 399f)
                lineTo(360f, 280f)
                lineTo(360f, 360f)
                lineTo(560f, 279f)
                lineTo(560f, 400f)
                lineTo(880f, 400f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 460.2f)
                lineTo(500f, 460.2f)
                lineTo(500f, 368f)
                lineTo(300f, 448f)
                lineTo(300f, 369f)
                lineTo(140f, 440f)
                lineTo(140f, 820f)
                close()
                moveTo(450f, 720f)
                lineTo(510f, 720f)
                lineTo(510f, 560f)
                lineTo(450f, 560f)
                lineTo(450f, 720f)
                close()
                moveTo(290f, 720f)
                lineTo(350f, 720f)
                lineTo(350f, 560f)
                lineTo(290f, 560f)
                lineTo(290f, 720f)
                close()
                moveTo(610f, 720f)
                lineTo(670f, 720f)
                lineTo(670f, 560f)
                lineTo(610f, 560f)
                lineTo(610f, 720f)
                close()
                moveTo(880f, 400f)
                lineTo(700f, 400f)
                lineTo(740f, 80f)
                lineTo(840f, 80f)
                lineTo(880f, 400f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
