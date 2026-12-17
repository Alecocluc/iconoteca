package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Opencode: ImageVector
    get() {
        if (_Opencode != null) {
            return _Opencode!!
        }
        _Opencode = ImageVector.Builder(
            name = "Opencode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 24f)
                horizontalLineTo(2f)
                verticalLineTo(0f)
                horizontalLineToRelative(20f)
                close()
                moveTo(17f, 4.8f)
                horizontalLineTo(7f)
                verticalLineToRelative(14.4f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _Opencode!!
    }

@Suppress("ObjectPropertyName")
private var _Opencode: ImageVector? = null
