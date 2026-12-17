package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Saltproject: ImageVector
    get() {
        if (_Saltproject != null) {
            return _Saltproject!!
        }
        _Saltproject = ImageVector.Builder(
            name = "Saltproject",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                verticalLineToRelative(10.56f)
                horizontalLineToRelative(12f)
                lineTo(18f, 12f)
                horizontalLineToRelative(6f)
                verticalLineTo(1.44f)
                horizontalLineTo(12f)
                lineTo(6f, 12f)
                close()
            }
        }.build()
        return _Saltproject!!
    }

@Suppress("ObjectPropertyName")
private var _Saltproject: ImageVector? = null
