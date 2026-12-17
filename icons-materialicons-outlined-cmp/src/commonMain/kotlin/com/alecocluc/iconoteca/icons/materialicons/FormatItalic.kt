package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FormatItalic: ImageVector
    get() {
        if (_FormatItalic != null) {
            return _FormatItalic!!
        }
        _FormatItalic = ImageVector.Builder(
            name = "FormatItalic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.21f)
                lineToRelative(-3.42f, 8f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2.21f)
                lineToRelative(3.42f, -8f)
                horizontalLineTo(18f)
                verticalLineTo(4f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _FormatItalic!!
    }

@Suppress("ObjectPropertyName")
private var _FormatItalic: ImageVector? = null
