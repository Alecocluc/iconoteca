package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ExpandLess: ImageVector
    get() {
        if (_ExpandLess != null) {
            return _ExpandLess!!
        }
        _ExpandLess = ImageVector.Builder(
            name = "ExpandLess",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.29f, 8.71f)
                lineTo(6.7f, 13.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(12f, 10.83f)
                lineToRelative(3.88f, 3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 8.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
            }
        }.build()
        return _ExpandLess!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandLess: ImageVector? = null
