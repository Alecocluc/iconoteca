package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MobiledataOff: ImageVector
    get() {
        if (_MobiledataOff != null) {
            return _MobiledataOff!!
        }
        _MobiledataOff = ImageVector.Builder(
            name = "MobiledataOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 7f)
                horizontalLineToRelative(3f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4.17f)
                lineToRelative(2f, 2f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(8f, 10.83f)
                verticalLineToRelative(6.18f)
                lineToRelative(-3f, 0.01f)
                lineTo(9f, 21f)
                lineToRelative(4f, -4f)
                lineToRelative(-3f, 0.01f)
                verticalLineToRelative(-4.18f)
                lineToRelative(9.78f, 9.78f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _MobiledataOff!!
    }

@Suppress("ObjectPropertyName")
private var _MobiledataOff: ImageVector? = null
