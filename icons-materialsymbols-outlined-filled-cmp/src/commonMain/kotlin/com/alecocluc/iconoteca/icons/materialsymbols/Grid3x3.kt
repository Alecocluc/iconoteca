package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Grid3x3: ImageVector
    get() {
        if (_Grid3x3 != null) {
            return _Grid3x3!!
        }
        _Grid3x3 = ImageVector.Builder(
            name = "Grid3x3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(333f, 800f)
                lineTo(333f, 627f)
                lineTo(160f, 627f)
                lineTo(160f, 567f)
                lineTo(333f, 567f)
                lineTo(333f, 393f)
                lineTo(160f, 393f)
                lineTo(160f, 333f)
                lineTo(333f, 333f)
                lineTo(333f, 160f)
                lineTo(393f, 160f)
                lineTo(393f, 333f)
                lineTo(567f, 333f)
                lineTo(567f, 160f)
                lineTo(627f, 160f)
                lineTo(627f, 333f)
                lineTo(800f, 333f)
                lineTo(800f, 393f)
                lineTo(627f, 393f)
                lineTo(627f, 567f)
                lineTo(800f, 567f)
                lineTo(800f, 627f)
                lineTo(627f, 627f)
                lineTo(627f, 800f)
                lineTo(567f, 800f)
                lineTo(567f, 627f)
                lineTo(393f, 627f)
                lineTo(393f, 800f)
                lineTo(333f, 800f)
                close()
                moveTo(393f, 567f)
                lineTo(567f, 567f)
                lineTo(567f, 393f)
                lineTo(393f, 393f)
                lineTo(393f, 567f)
                close()
            }
        }.build()
        return _Grid3x3!!
    }

@Suppress("ObjectPropertyName")
private var _Grid3x3: ImageVector? = null
