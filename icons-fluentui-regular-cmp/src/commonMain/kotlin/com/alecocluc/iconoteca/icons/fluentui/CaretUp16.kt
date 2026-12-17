package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretUp16: ImageVector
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
                moveTo(4.14f, 9.43f)
                arcTo(1f, 1f, 0f, false, false, 4.96f, 11f)
                horizontalLineToRelative(6.08f)
                arcToRelative(1f, 1f, 0f, false, false, 0.82f, -1.57f)
                lineTo(9.23f, 5.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.46f, 0f)
                lineTo(4.14f, 9.43f)
                close()
                moveToRelative(0.82f, 0.57f)
                lineTo(7.59f, 6.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.82f, 0f)
                lineTo(11.04f, 10f)
                horizontalLineTo(4.96f)
                close()
            }
        }.build()
        return _CaretUp16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp16: ImageVector? = null
