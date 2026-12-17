package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GasMeter: ImageVector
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
                moveTo(320f, 880f)
                quadTo(254f, 880f, 207f, 833f)
                quadTo(160f, 786f, 160f, 720f)
                lineTo(160f, 320f)
                quadTo(160f, 254f, 207f, 207f)
                quadTo(254f, 160f, 320f, 160f)
                lineTo(370f, 160f)
                lineTo(370f, 80f)
                lineTo(430f, 80f)
                lineTo(430f, 160f)
                lineTo(530f, 160f)
                lineTo(530f, 80f)
                lineTo(590f, 80f)
                lineTo(590f, 160f)
                lineTo(640f, 160f)
                quadTo(706f, 160f, 753f, 207f)
                quadTo(800f, 254f, 800f, 320f)
                lineTo(800f, 720f)
                quadTo(800f, 786f, 753f, 833f)
                quadTo(706f, 880f, 640f, 880f)
                lineTo(320f, 880f)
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
            }
        }.build()
        return _GasMeter!!
    }

@Suppress("ObjectPropertyName")
private var _GasMeter: ImageVector? = null
