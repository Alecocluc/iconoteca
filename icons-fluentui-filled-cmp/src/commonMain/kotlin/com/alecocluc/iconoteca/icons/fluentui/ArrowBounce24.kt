package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBounce24: ImageVector
    get() {
        if (_ArrowBounce24 != null) {
            return _ArrowBounce24!!
        }
        _ArrowBounce24 = ImageVector.Builder(
            name = "ArrowBounce24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9.41f)
                lineToRelative(8.04f, 8.05f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineTo(21.7f, 9.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineToRelative(-7.54f, 7.55f)
                lineTo(5.41f, 8f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
        }.build()
        return _ArrowBounce24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce24: ImageVector? = null
