package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WebStories: ImageVector
    get() {
        if (_WebStories != null) {
            return _WebStories!!
        }
        _WebStories = ImageVector.Builder(
            name = "WebStories",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveTo(2f, 2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(13f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(19f, 16f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(6f)
                horizontalLineTo(21f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _WebStories!!
    }

@Suppress("ObjectPropertyName")
private var _WebStories: ImageVector? = null
