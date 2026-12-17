package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CallMerge: ImageVector
    get() {
        if (_CallMerge != null) {
            return _CallMerge!!
        }
        _CallMerge = ImageVector.Builder(
            name = "CallMerge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.997f, 20.41f)
                lineToRelative(-3.408f, -3.407f)
                lineToRelative(1.4f, -1.407f)
                lineToRelative(3.41f, 3.408f)
                close()
                moveTo(5.59f, 19f)
                lineTo(7f, 20.41f)
                lineToRelative(6f, -6f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.5f)
                lineTo(12f, 3.5f)
                lineTo(7.5f, 8f)
                horizontalLineTo(11f)
                verticalLineToRelative(5.59f)
                close()
            }
        }.build()
        return _CallMerge!!
    }

@Suppress("ObjectPropertyName")
private var _CallMerge: ImageVector? = null
