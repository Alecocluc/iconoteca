package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretUp16: ImageVector
    get() {
        if (_CaretUp16 != null) {
            return _CaretUp16!!
        }
        _CaretUp16 = ImageVector.Builder(
            name = "CaretUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.96f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, -0.82f, -1.57f)
                lineToRelative(2.63f, -3.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.46f, 0f)
                lineToRelative(2.63f, 3.79f)
                arcToRelative(1f, 1f, 0f, false, true, -0.82f, 1.57f)
                horizontalLineTo(4.96f)
                close()
            }
        }.build()
        return _CaretUp16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp16: ImageVector? = null
