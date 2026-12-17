package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Grid3x3Off: ImageVector
    get() {
        if (_Grid3x3Off != null) {
            return _Grid3x3Off!!
        }
        _Grid3x3Off = ImageVector.Builder(
            name = "Grid3x3Off",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(712f, 627f)
                lineTo(652f, 567f)
                lineTo(800f, 567f)
                lineTo(800f, 627f)
                lineTo(712f, 627f)
                close()
                moveTo(627f, 542f)
                lineTo(418f, 333f)
                lineTo(567f, 333f)
                lineTo(567f, 160f)
                lineTo(627f, 160f)
                lineTo(627f, 333f)
                lineTo(800f, 333f)
                lineTo(800f, 393f)
                lineTo(627f, 393f)
                lineTo(627f, 542f)
                close()
                moveTo(393f, 307f)
                lineTo(333f, 247f)
                lineTo(333f, 160f)
                lineTo(393f, 160f)
                lineTo(393f, 307f)
                close()
                moveTo(821f, 906f)
                lineTo(627f, 713f)
                lineTo(627f, 800f)
                lineTo(567f, 800f)
                lineTo(567f, 653f)
                lineTo(541f, 627f)
                lineTo(393f, 627f)
                lineTo(393f, 800f)
                lineTo(333f, 800f)
                lineTo(333f, 627f)
                lineTo(160f, 627f)
                lineTo(160f, 567f)
                lineTo(333f, 567f)
                lineTo(333f, 419f)
                lineTo(307f, 393f)
                lineTo(160f, 393f)
                lineTo(160f, 333f)
                lineTo(246f, 333f)
                lineTo(70f, 157f)
                lineTo(113f, 114f)
                lineTo(863f, 864f)
                lineTo(821f, 906f)
                close()
            }
        }.build()
        return _Grid3x3Off!!
    }

@Suppress("ObjectPropertyName")
private var _Grid3x3Off: ImageVector? = null
