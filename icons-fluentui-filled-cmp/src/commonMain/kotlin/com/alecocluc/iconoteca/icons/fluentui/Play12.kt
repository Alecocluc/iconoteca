package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Play12: ImageVector
    get() {
        if (_Play12 != null) {
            return _Play12!!
        }
        _Play12 = ImageVector.Builder(
            name = "Play12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.5f, 0.86f)
                verticalLineToRelative(6.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.5f, 0.87f)
                lineToRelative(5.49f, -3.14f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.74f)
                lineTo(4.49f, 2f)
                close()
            }
        }.build()
        return _Play12!!
    }

@Suppress("ObjectPropertyName")
private var _Play12: ImageVector? = null
