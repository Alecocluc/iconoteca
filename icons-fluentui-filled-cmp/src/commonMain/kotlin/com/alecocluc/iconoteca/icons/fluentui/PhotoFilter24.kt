package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhotoFilter24: ImageVector
    get() {
        if (_PhotoFilter24 != null) {
            return _PhotoFilter24!!
        }
        _PhotoFilter24 = ImageVector.Builder(
            name = "PhotoFilter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.18f, 5.32f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -9.36f, 9.36f)
                arcTo(7.5f, 7.5f, 0f, false, true, 9.5f, 2f)
                close()
                moveTo(17f, 9.6f)
                verticalLineToRelative(-0.1f)
                arcTo(7.5f, 7.5f, 0f, false, true, 9.6f, 17f)
                arcTo(5.5f, 5.5f, 0f, true, false, 17f, 9.6f)
                close()
                moveTo(9.5f, 4f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7f, 14.4f)
                verticalLineToRelative(0.1f)
                arcTo(7.5f, 7.5f, 0f, false, true, 14.4f, 7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.9f, -3f)
                close()
            }
        }.build()
        return _PhotoFilter24!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFilter24: ImageVector? = null
