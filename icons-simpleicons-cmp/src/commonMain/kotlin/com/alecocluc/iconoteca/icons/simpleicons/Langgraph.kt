package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Langgraph: ImageVector
    get() {
        if (_Langgraph != null) {
            return _Langgraph!!
        }
        _Langgraph = ImageVector.Builder(
            name = "Langgraph",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 19f)
                horizontalLineTo(10f)
                arcTo(5f, 5f, 0f, true, true, 5f, 14f)
                close()
                moveTo(19f, 14f)
                arcTo(5f, 5f, 0f, true, true, 14f, 19f)
                horizontalLineTo(19f)
                close()
                moveTo(10f, 5f)
                arcTo(5f, 5f, 0f, true, false, 5f, 10f)
                verticalLineTo(5f)
                close()
                moveTo(19f, 5f)
                verticalLineTo(10f)
                arcTo(5f, 5f, 0f, true, false, 14f, 5f)
                close()
            }
        }.build()
        return _Langgraph!!
    }

@Suppress("ObjectPropertyName")
private var _Langgraph: ImageVector? = null
