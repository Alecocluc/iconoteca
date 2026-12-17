package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Play12: ImageVector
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
                moveTo(3f, 2.86f)
                arcTo(1f, 1f, 0f, false, true, 4.5f, 2f)
                lineToRelative(5.49f, 3.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.74f)
                lineTo(4.49f, 10f)
                arcTo(1f, 1f, 0f, false, true, 3f, 9.14f)
                verticalLineTo(2.86f)
                close()
                moveTo(9.5f, 6f)
                lineTo(4f, 2.86f)
                verticalLineToRelative(6.28f)
                lineTo(9.5f, 6f)
                close()
            }
        }.build()
        return _Play12!!
    }

@Suppress("ObjectPropertyName")
private var _Play12: ImageVector? = null
