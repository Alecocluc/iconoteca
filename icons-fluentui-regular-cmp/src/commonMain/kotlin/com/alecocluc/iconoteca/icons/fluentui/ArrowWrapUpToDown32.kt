package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowWrapUpToDown32: ImageVector
    get() {
        if (_ArrowWrapUpToDown32 != null) {
            return _ArrowWrapUpToDown32!!
        }
        _ArrowWrapUpToDown32 = ImageVector.Builder(
            name = "ArrowWrapUpToDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(19.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                verticalLineToRelative(-15f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(18.09f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineTo(26f, 26.6f)
                verticalLineTo(8.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                verticalLineToRelative(15f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _ArrowWrapUpToDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrapUpToDown32: ImageVector? = null
