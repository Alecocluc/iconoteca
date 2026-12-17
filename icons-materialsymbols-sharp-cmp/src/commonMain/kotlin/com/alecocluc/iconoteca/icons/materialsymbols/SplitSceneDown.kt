package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitSceneDown: ImageVector
    get() {
        if (_SplitSceneDown != null) {
            return _SplitSceneDown!!
        }
        _SplitSceneDown = ImageVector.Builder(
            name = "SplitSceneDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 390f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 390f)
                lineTo(740f, 390f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 390f)
                lineTo(160f, 390f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(800f, 510f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 180f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                close()
            }
        }.build()
        return _SplitSceneDown!!
    }

@Suppress("ObjectPropertyName")
private var _SplitSceneDown: ImageVector? = null
