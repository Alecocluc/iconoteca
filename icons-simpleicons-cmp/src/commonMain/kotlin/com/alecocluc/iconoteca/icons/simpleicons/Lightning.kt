package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lightning: ImageVector
    get() {
        if (_Lightning != null) {
            return _Lightning!!
        }
        _Lightning = ImageVector.Builder(
            name = "Lightning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.75f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.25f, -6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-1.775f, 18f)
                lineToRelative(1.08f, -4.657f)
                lineToRelative(-2.428f, -2.397f)
                lineTo(13.79f, 6f)
                lineToRelative(-1.082f, 4.665f)
                lineToRelative(2.414f, 2.384f)
                close()
            }
        }.build()
        return _Lightning!!
    }

@Suppress("ObjectPropertyName")
private var _Lightning: ImageVector? = null
