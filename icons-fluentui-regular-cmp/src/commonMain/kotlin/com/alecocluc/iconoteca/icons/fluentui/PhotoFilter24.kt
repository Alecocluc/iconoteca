package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhotoFilter24: ImageVector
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
                moveToRelative(7.49f, 7.04f)
                verticalLineToRelative(0.22f)
                lineToRelative(0.01f, 0.24f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.96f, 7.49f)
                arcToRelative(6f, 6f, 0f, true, false, 7.95f, -7.95f)
                close()
                moveTo(9.5f, 3.5f)
                arcToRelative(6f, 6f, 0f, false, false, -2.49f, 11.46f)
                verticalLineToRelative(-0.22f)
                lineTo(7f, 14.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.96f, -7.49f)
                arcTo(6f, 6f, 0f, false, false, 9.5f, 3.5f)
                close()
            }
        }.build()
        return _PhotoFilter24!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFilter24: ImageVector? = null
