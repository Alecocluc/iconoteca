package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Substack: ImageVector
    get() {
        if (_Substack != null) {
            return _Substack!!
        }
        _Substack = ImageVector.Builder(
            name = "Substack",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 512f)
                lineTo(224f, 386.4f)
                lineTo(0f, 512f)
                lineTo(0f, 230.7f)
                lineTo(448f, 230.7f)
                lineTo(448f, 512f)
                close()
                moveToRelative(0f, -336.2f)
                lineToRelative(-448f, 0f)
                lineToRelative(0f, -60.5f)
                lineToRelative(448f, 0f)
                lineToRelative(0f, 60.5f)
                close()
                moveTo(448f, 0f)
                lineTo(448f, 60.5f)
                lineTo(0f, 60.5f)
                lineTo(0f, 0f)
                lineTo(448f, 0f)
                close()
            }
        }.build()
        return _Substack!!
    }

@Suppress("ObjectPropertyName")
private var _Substack: ImageVector? = null
