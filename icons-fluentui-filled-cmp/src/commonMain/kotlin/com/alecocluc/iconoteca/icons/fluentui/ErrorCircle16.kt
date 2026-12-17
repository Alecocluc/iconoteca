package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ErrorCircle16: ImageVector
    get() {
        if (_ErrorCircle16 != null) {
            return _ErrorCircle16!!
        }
        _ErrorCircle16 = ImageVector.Builder(
            name = "ErrorCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(0f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.09f)
                verticalLineTo(4.91f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 4.5f)
                close()
            }
        }.build()
        return _ErrorCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircle16: ImageVector? = null
