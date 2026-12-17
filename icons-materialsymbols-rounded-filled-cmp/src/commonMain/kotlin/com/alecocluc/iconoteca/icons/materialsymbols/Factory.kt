package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Factory: ImageVector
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
                quadTo(115f, 880f, 97.5f, 862.5f)
                quadTo(80f, 845f, 80f, 820f)
                lineTo(80f, 439f)
                quadTo(80f, 421f, 90f, 405.5f)
                quadTo(100f, 390f, 117f, 383f)
                lineTo(318f, 298f)
                quadTo(333f, 292f, 346.5f, 300.5f)
                quadTo(360f, 309f, 360f, 325f)
                lineTo(360f, 360f)
                lineTo(519f, 296f)
                quadTo(534f, 290f, 547f, 299f)
                quadTo(560f, 308f, 560f, 324f)
                lineTo(560f, 400f)
                lineTo(880f, 400f)
                lineTo(880f, 820f)
                quadTo(880f, 845f, 862.5f, 862.5f)
                quadTo(845f, 880f, 820f, 880f)
                lineTo(140f, 880f)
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
                moveTo(875f, 360f)
                lineTo(705f, 360f)
                lineTo(737f, 106f)
                quadTo(739f, 95f, 747f, 87.5f)
                quadTo(755f, 80f, 766f, 80f)
                lineTo(814f, 80f)
                quadTo(825f, 80f, 833f, 87.5f)
                quadTo(841f, 95f, 843f, 106f)
                lineTo(875f, 360f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
