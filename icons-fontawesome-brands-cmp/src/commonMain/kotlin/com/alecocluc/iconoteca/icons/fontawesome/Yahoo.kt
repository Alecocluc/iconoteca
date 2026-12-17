package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Yahoo: ImageVector
    get() {
        if (_Yahoo != null) {
            return _Yahoo!!
        }
        _Yahoo = ImageVector.Builder(
            name = "Yahoo",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.8f, 141.1f)
                lineToRelative(-56.7f, 143.2f)
                lineToRelative(-56f, -143.2f)
                lineToRelative(-96.1f, 0f)
                lineToRelative(105.8f, 249.1f)
                lineToRelative(-38.6f, 89.8f)
                lineToRelative(94.2f, 0f)
                lineToRelative(140.9f, -338.9f)
                lineToRelative(-93.6f, 0f)
                close()
                moveTo(329.2f, 276.9f)
                arcToRelative(58.2f, 58.2f, 0f, true, false, 0f, 116.4f)
                arcToRelative(58.2f, 58.2f, 0f, true, false, 0f, -116.4f)
                close()
                moveTo(394.7f, 32f)
                lineToRelative(-93f, 223.5f)
                lineToRelative(104.8f, 0f)
                lineToRelative(92.6f, -223.5f)
                lineToRelative(-104.4f, 0f)
                close()
            }
        }.build()
        return _Yahoo!!
    }

@Suppress("ObjectPropertyName")
private var _Yahoo: ImageVector? = null
