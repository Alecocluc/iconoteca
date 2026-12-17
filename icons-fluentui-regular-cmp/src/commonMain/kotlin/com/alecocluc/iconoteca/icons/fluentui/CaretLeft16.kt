package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretLeft16: ImageVector
    get() {
        if (_CaretLeft16 != null) {
            return _CaretLeft16!!
        }
        _CaretLeft16 = ImageVector.Builder(
            name = "CaretLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.43f, 11.86f)
                arcToRelative(1f, 1f, 0f, false, false, 1.57f, -0.82f)
                verticalLineTo(4.96f)
                arcToRelative(1f, 1f, 0f, false, false, -1.57f, -0.82f)
                lineTo(5.64f, 6.77f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.46f)
                lineToRelative(3.79f, 2.63f)
                close()
                moveToRelative(0.57f, -0.82f)
                lineTo(6.22f, 8.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.82f)
                lineTo(10f, 4.96f)
                verticalLineToRelative(6.08f)
                close()
            }
        }.build()
        return _CaretLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft16: ImageVector? = null
