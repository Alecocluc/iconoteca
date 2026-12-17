package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PlayDisabled: ImageVector
    get() {
        if (_PlayDisabled != null) {
            return _PlayDisabled!!
        }
        _PlayDisabled = ImageVector.Builder(
            name = "PlayDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.19f)
                verticalLineTo(5f)
                lineToRelative(11f, 7f)
                lineToRelative(-2.55f, 1.63f)
                lineTo(8f, 5.19f)
                close()
                moveToRelative(12f, 14.54f)
                lineToRelative(-5.11f, -5.11f)
                lineTo(8f, 7.73f)
                lineTo(4.27f, 4f)
                lineTo(3f, 5.27f)
                lineToRelative(5f, 5f)
                verticalLineTo(19f)
                lineToRelative(5.33f, -3.4f)
                lineToRelative(5.4f, 5.4f)
                lineTo(20f, 19.73f)
                close()
            }
        }.build()
        return _PlayDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayDisabled: ImageVector? = null
