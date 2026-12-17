package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretLeft16: ImageVector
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
                moveTo(9.43f, 11.84f)
                arcToRelative(1f, 1f, 0f, false, false, 1.57f, -0.82f)
                verticalLineTo(4.98f)
                arcToRelative(1f, 1f, 0f, false, false, -1.57f, -0.82f)
                lineTo(5.64f, 6.78f)
                curveToRelative(-0.85f, 0.59f, -0.85f, 1.85f, 0f, 2.44f)
                lineToRelative(3.79f, 2.62f)
                close()
            }
        }.build()
        return _CaretLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft16: ImageVector? = null
