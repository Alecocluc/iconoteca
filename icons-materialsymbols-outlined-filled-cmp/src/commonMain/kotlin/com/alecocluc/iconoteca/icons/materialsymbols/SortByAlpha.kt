package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SortByAlpha: ImageVector
    get() {
        if (_SortByAlpha != null) {
            return _SortByAlpha!!
        }
        _SortByAlpha = ImageVector.Builder(
            name = "SortByAlpha",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 680f)
                lineTo(242f, 280f)
                lineTo(305f, 280f)
                lineTo(466f, 680f)
                lineTo(403f, 680f)
                lineTo(365f, 581f)
                lineTo(181f, 581f)
                lineTo(143f, 680f)
                lineTo(80f, 680f)
                close()
                moveTo(201f, 529f)
                lineTo(345f, 529f)
                lineTo(275f, 344f)
                lineTo(271f, 344f)
                lineTo(201f, 529f)
                close()
                moveTo(548f, 680f)
                lineTo(548f, 618f)
                lineTo(781f, 332f)
                lineTo(566f, 332f)
                lineTo(566f, 280f)
                lineTo(838f, 280f)
                lineTo(838f, 343f)
                lineTo(607f, 628f)
                lineTo(840f, 628f)
                lineTo(840f, 680f)
                lineTo(548f, 680f)
                close()
                moveTo(384f, 176f)
                lineTo(480f, 80f)
                lineTo(576f, 176f)
                lineTo(384f, 176f)
                close()
                moveTo(480f, 880f)
                lineTo(384f, 784f)
                lineTo(576f, 784f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _SortByAlpha!!
    }

@Suppress("ObjectPropertyName")
private var _SortByAlpha: ImageVector? = null
