package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretDown16: ImageVector
    get() {
        if (_CaretDown16 != null) {
            return _CaretDown16!!
        }
        _CaretDown16 = ImageVector.Builder(
            name = "CaretDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.14f, 6.57f)
                arcTo(1f, 1f, 0f, false, true, 4.96f, 5f)
                horizontalLineToRelative(6.08f)
                arcToRelative(1f, 1f, 0f, false, true, 0.82f, 1.57f)
                lineToRelative(-2.63f, 3.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.46f, 0f)
                lineTo(4.14f, 6.57f)
                close()
                moveTo(4.96f, 6f)
                lineToRelative(2.63f, 3.78f)
                curveToRelative(0.2f, 0.29f, 0.62f, 0.29f, 0.82f, 0f)
                lineTo(11.04f, 6f)
                horizontalLineTo(4.96f)
                close()
            }
        }.build()
        return _CaretDown16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown16: ImageVector? = null
