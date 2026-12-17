package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Placeholder: ImageVector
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
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 12f)
                verticalLineTo(206.34f)
                lineTo(49.66f, 44f)
                horizontalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 212f, 48f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(49.66f)
                lineTo(206.34f, 212f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
            }
        }.build()
        return _Placeholder!!
    }

@Suppress("ObjectPropertyName")
private var _Placeholder: ImageVector? = null
