package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vllm: ImageVector
    get() {
        if (_Vllm != null) {
            return _Vllm!!
        }
        _Vllm = ImageVector.Builder(
            name = "Vllm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.6f, 0f)
                lineToRelative(-8.721f, 4.59f)
                lineTo(9.829f, 24f)
                horizontalLineToRelative(7.41f)
                close()
                moveTo(9.83f, 24f)
                verticalLineTo(5.142f)
                horizontalLineTo(0.4f)
                close()
            }
        }.build()
        return _Vllm!!
    }

@Suppress("ObjectPropertyName")
private var _Vllm: ImageVector? = null
