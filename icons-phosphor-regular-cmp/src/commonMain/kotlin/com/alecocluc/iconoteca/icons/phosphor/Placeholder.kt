package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Placeholder: ImageVector
    get() {
        if (_Placeholder != null) {
            return _Placeholder!!
        }
        _Placeholder = ImageVector.Builder(
            name = "Placeholder",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(48f, 208f)
                verticalLineTo(59.31f)
                lineTo(196.69f, 208f)
                close()
                moveTo(59.31f, 48f)
                horizontalLineTo(208f)
                verticalLineTo(196.7f)
                close()
            }
        }.build()
        return _Placeholder!!
    }

@Suppress("ObjectPropertyName")
private var _Placeholder: ImageVector? = null
