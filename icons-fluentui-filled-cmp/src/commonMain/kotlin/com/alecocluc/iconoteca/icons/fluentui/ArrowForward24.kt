package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForward24: ImageVector
    get() {
        if (_ArrowForward24 != null) {
            return _ArrowForward24!!
        }
        _ArrowForward24 = ImageVector.Builder(
            name = "ArrowForward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.3f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(3.29f, -3.3f)
                horizontalLineTo(11f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(6.59f)
                lineToRelative(-3.3f, -3.3f)
                close()
            }
        }.build()
        return _ArrowForward24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward24: ImageVector? = null
