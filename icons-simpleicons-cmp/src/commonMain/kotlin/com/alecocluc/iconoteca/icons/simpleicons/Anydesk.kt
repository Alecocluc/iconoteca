package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Anydesk: ImageVector
    get() {
        if (_Anydesk != null) {
            return _Anydesk!!
        }
        _Anydesk = ImageVector.Builder(
            name = "Anydesk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.322f, 3.677f)
                lineTo(0f, 12f)
                lineToRelative(8.322f, 8.323f)
                lineTo(16.645f, 12f)
                close()
                moveToRelative(7.371f, 0.01f)
                lineToRelative(-1.849f, 1.85f)
                lineToRelative(6.49f, 6.456f)
                lineToRelative(-6.49f, 6.49f)
                lineToRelative(1.85f, 1.817f)
                lineTo(24f, 11.993f)
                close()
            }
        }.build()
        return _Anydesk!!
    }

@Suppress("ObjectPropertyName")
private var _Anydesk: ImageVector? = null
