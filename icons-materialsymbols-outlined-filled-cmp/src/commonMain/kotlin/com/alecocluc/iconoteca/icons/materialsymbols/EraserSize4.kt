package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EraserSize4: ImageVector
    get() {
        if (_EraserSize4 != null) {
            return _EraserSize4!!
        }
        _EraserSize4 = ImageVector.Builder(
            name = "EraserSize4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(392.73f, 800f)
                quadTo(296f, 800f, 228f, 731.98f)
                quadTo(160f, 663.96f, 160f, 567.35f)
                quadTo(160f, 522f, 176.5f, 479f)
                quadTo(193f, 436f, 228f, 402f)
                lineTo(401f, 228f)
                quadTo(436f, 194f, 478.85f, 177f)
                quadTo(521.7f, 160f, 567.01f, 160f)
                quadTo(663.55f, 160f, 731.78f, 228.22f)
                quadTo(800f, 296.45f, 800f, 392.99f)
                quadTo(800f, 438.3f, 783f, 481.15f)
                quadTo(766f, 524f, 732f, 559f)
                lineTo(558f, 732f)
                quadTo(524f, 767f, 481.06f, 783.5f)
                quadTo(438.13f, 800f, 392.73f, 800f)
                close()
            }
        }.build()
        return _EraserSize4!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSize4: ImageVector? = null
