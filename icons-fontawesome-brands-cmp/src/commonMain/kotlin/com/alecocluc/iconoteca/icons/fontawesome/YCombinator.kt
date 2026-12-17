package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.YCombinator: ImageVector
    get() {
        if (_YCombinator != null) {
            return _YCombinator!!
        }
        _YCombinator = ImageVector.Builder(
            name = "YCombinator",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 32f)
                lineToRelative(0f, 448f)
                lineToRelative(-448f, 0f)
                lineToRelative(0f, -448f)
                lineToRelative(448f, 0f)
                close()
                moveTo(236f, 287.5f)
                lineToRelative(77.5f, -145.5f)
                lineToRelative(-32.7f, 0f)
                lineToRelative(-45.8f, 91f)
                curveToRelative(-4.7f, 9.3f, -9f, 18.3f, -12.8f, 26.8f)
                lineToRelative(-12.2f, -26.8f)
                lineToRelative(-45.2f, -91f)
                lineToRelative(-35f, 0f)
                lineToRelative(76.7f, 143.8f)
                lineToRelative(0f, 94.5f)
                lineToRelative(29.5f, 0f)
                lineToRelative(0f, -92.8f)
                close()
            }
        }.build()
        return _YCombinator!!
    }

@Suppress("ObjectPropertyName")
private var _YCombinator: ImageVector? = null
