package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PlayDisabled: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 12.83f)
                verticalLineToRelative(2.53f)
                lineToRelative(1.55f, -0.99f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(8f, 10.83f)
                verticalLineTo(19f)
                lineToRelative(4.99f, -3.18f)
                lineToRelative(6.78f, 6.78f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(10f, 15.36f)
                verticalLineToRelative(-2.53f)
                lineToRelative(1.55f, 1.55f)
                lineToRelative(-1.55f, 0.98f)
                close()
                moveTo(19f, 12f)
                lineTo(8f, 5f)
                verticalLineToRelative(0.17f)
                lineToRelative(8.45f, 8.45f)
                lineTo(19f, 12f)
                close()
            }
        }.build()
        return _PlayDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayDisabled: ImageVector? = null
