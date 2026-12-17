package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mermaid: ImageVector
    get() {
        if (_Mermaid != null) {
            return _Mermaid!!
        }
        _Mermaid = ImageVector.Builder(
            name = "Mermaid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.99f, 2.115f)
                arcTo(12.223f, 12.223f, 0f, false, false, 12f, 10.149f)
                arcTo(12.223f, 12.223f, 0f, false, false, 0.01f, 2.115f)
                arcToRelative(12.23f, 12.23f, 0f, false, false, 5.32f, 10.604f)
                arcToRelative(6.562f, 6.562f, 0f, false, true, 2.845f, 5.423f)
                verticalLineToRelative(3.754f)
                horizontalLineToRelative(7.65f)
                verticalLineToRelative(-3.754f)
                arcToRelative(6.561f, 6.561f, 0f, false, true, 2.844f, -5.423f)
                arcToRelative(12.223f, 12.223f, 0f, false, false, 5.32f, -10.604f)
                close()
            }
        }.build()
        return _Mermaid!!
    }

@Suppress("ObjectPropertyName")
private var _Mermaid: ImageVector? = null
