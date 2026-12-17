package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Factory: ImageVector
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
                moveTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 439f)
                quadTo(80f, 420.62f, 90f, 405.31f)
                quadTo(100f, 390f, 117f, 383f)
                lineTo(318f, 298f)
                quadTo(333f, 292f, 346.5f, 300.25f)
                quadTo(360f, 308.5f, 360f, 325f)
                lineTo(360f, 360f)
                lineTo(519f, 296f)
                quadTo(534f, 290f, 547f, 299.07f)
                quadTo(560f, 308.13f, 560f, 324f)
                lineTo(560f, 400f)
                lineTo(880f, 400f)
                lineTo(880f, 820f)
                quadTo(880f, 844.75f, 862.38f, 862.37f)
                quadTo(844.75f, 880f, 820f, 880f)
                lineTo(140f, 880f)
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
                lineTo(737f, 106f)
                quadTo(739f, 95f, 747.03f, 87.5f)
                quadTo(755.05f, 80f, 766f, 80f)
                lineTo(814f, 80f)
                quadTo(824.95f, 80f, 832.97f, 87.5f)
                quadTo(841f, 95f, 843f, 106f)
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
