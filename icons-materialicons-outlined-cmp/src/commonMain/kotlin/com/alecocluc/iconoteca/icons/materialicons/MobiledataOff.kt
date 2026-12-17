package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MobiledataOff: ImageVector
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
                moveToRelative(16f, 6.82f)
                lineToRelative(1.59f, 1.59f)
                lineTo(19f, 7f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(14f, 6.82f)
                verticalLineToRelative(4.35f)
                lineToRelative(2f, 2f)
                close()
                moveTo(1.39f, 4.22f)
                lineTo(8f, 10.83f)
                verticalLineToRelative(6.35f)
                lineToRelative(-1.59f, -1.59f)
                lineTo(5f, 17f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(10f, 17.18f)
                verticalLineToRelative(-4.35f)
                lineToRelative(9.78f, 9.78f)
                lineToRelative(1.41f, -1.42f)
                lineTo(2.81f, 2.81f)
                close()
            }
        }.build()
        return _MobiledataOff!!
    }

@Suppress("ObjectPropertyName")
private var _MobiledataOff: ImageVector? = null
