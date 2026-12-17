package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DriveFileMove: ImageVector
    get() {
        if (_DriveFileMove != null) {
            return _DriveFileMove!!
        }
        _DriveFileMove = ImageVector.Builder(
            name = "DriveFileMove",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6f)
                horizontalLineTo(12f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(6f)
                close()
                moveTo(12f, 17f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineTo(9f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
                close()
            }
        }.build()
        return _DriveFileMove!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileMove: ImageVector? = null
