package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDown32: ImageVector
    get() {
        if (_ArrowCircleDown32 != null) {
            return _ArrowCircleDown32!!
        }
        _ArrowCircleDown32 = ImageVector.Builder(
            name = "ArrowCircleDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 15.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4.3f, 4.29f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(9.59f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _ArrowCircleDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDown32: ImageVector? = null
