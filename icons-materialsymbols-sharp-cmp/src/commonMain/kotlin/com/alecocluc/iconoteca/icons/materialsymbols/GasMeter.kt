package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.GasMeter: ImageVector
    get() {
        if (_GasMeter != null) {
            return _GasMeter!!
        }
        _GasMeter = ImageVector.Builder(
            name = "GasMeter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 160f)
                lineTo(370f, 160f)
                lineTo(370f, 80f)
                lineTo(430f, 80f)
                lineTo(430f, 160f)
                lineTo(530f, 160f)
                lineTo(530f, 80f)
                lineTo(590f, 80f)
                lineTo(590f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 820f)
                close()
                moveTo(320f, 380f)
                lineTo(640f, 380f)
                lineTo(640f, 320f)
                lineTo(320f, 320f)
                lineTo(320f, 380f)
                close()
                moveTo(480f, 695f)
                quadTo(513f, 695f, 536.5f, 671.5f)
                quadTo(560f, 648f, 560f, 616f)
                quadTo(560f, 590f, 545f, 571f)
                quadTo(530f, 552f, 480f, 495f)
                quadTo(430f, 553f, 415f, 571.5f)
                quadTo(400f, 590f, 400f, 616f)
                quadTo(400f, 648f, 423.5f, 671.5f)
                quadTo(447f, 695f, 480f, 695f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 220f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _GasMeter!!
    }

@Suppress("ObjectPropertyName")
private var _GasMeter: ImageVector? = null
