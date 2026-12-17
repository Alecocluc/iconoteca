package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InstantMix: ImageVector
    get() {
        if (_InstantMix != null) {
            return _InstantMix!!
        }
        _InstantMix = ImageVector.Builder(
            name = "InstantMix",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202f, 800f)
                lineTo(202f, 506f)
                lineTo(120f, 506f)
                lineTo(120f, 446f)
                lineTo(344f, 446f)
                lineTo(344f, 506f)
                lineTo(262f, 506f)
                lineTo(262f, 800f)
                lineTo(202f, 800f)
                close()
                moveTo(202f, 386f)
                lineTo(202f, 160f)
                lineTo(262f, 160f)
                lineTo(262f, 386f)
                lineTo(202f, 386f)
                close()
                moveTo(368f, 345f)
                lineTo(368f, 285f)
                lineTo(450f, 285f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 285f)
                lineTo(592f, 285f)
                lineTo(592f, 345f)
                lineTo(368f, 345f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 405f)
                lineTo(510f, 405f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(698f, 800f)
                lineTo(698f, 673f)
                lineTo(616f, 673f)
                lineTo(616f, 613f)
                lineTo(840f, 613f)
                lineTo(840f, 673f)
                lineTo(758f, 673f)
                lineTo(758f, 800f)
                lineTo(698f, 800f)
                close()
                moveTo(698f, 553f)
                lineTo(698f, 160f)
                lineTo(758f, 160f)
                lineTo(758f, 553f)
                lineTo(698f, 553f)
                close()
            }
        }.build()
        return _InstantMix!!
    }

@Suppress("ObjectPropertyName")
private var _InstantMix: ImageVector? = null
