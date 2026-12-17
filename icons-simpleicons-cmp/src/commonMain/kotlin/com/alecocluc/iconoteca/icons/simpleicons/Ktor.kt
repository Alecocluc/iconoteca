package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ktor: ImageVector
    get() {
        if (_Ktor != null) {
            return _Ktor!!
        }
        _Ktor = ImageVector.Builder(
            name = "Ktor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 0f)
                lineTo(0f, 8f)
                lineToRelative(8f, 8f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(8f)
                lineToRelative(8f, 8f)
                lineToRelative(8f, -8f)
                close()
            }
        }.build()
        return _Ktor!!
    }

@Suppress("ObjectPropertyName")
private var _Ktor: ImageVector? = null
