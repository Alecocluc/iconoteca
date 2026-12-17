package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Label: ImageVector
    get() {
        if (_Label != null) {
            return _Label!!
        }
        _Label = ImageVector.Builder(
            name = "Label",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.03f, 5f)
                lineTo(3f, 5.01f)
                verticalLineToRelative(13.98f)
                lineToRelative(14.03f, 0.01f)
                lineTo(22f, 12f)
                lineToRelative(-4.97f, -7f)
                close()
            }
        }.build()
        return _Label!!
    }

@Suppress("ObjectPropertyName")
private var _Label: ImageVector? = null
