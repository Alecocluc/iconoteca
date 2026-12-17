package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DriveFileRenameOutline: ImageVector
    get() {
        if (_DriveFileRenameOutline != null) {
            return _DriveFileRenameOutline!!
        }
        _DriveFileRenameOutline = ImageVector.Builder(
            name = "DriveFileRenameOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 16f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-2.94f, -8.81f)
                lineTo(3f, 16.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.75f)
                lineToRelative(9.06f, -9.06f)
                close()
                moveToRelative(1.072f, -1.067f)
                lineToRelative(2.539f, -2.539f)
                lineToRelative(3.747f, 3.748f)
                lineTo(16.88f, 9.87f)
                close()
            }
        }.build()
        return _DriveFileRenameOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileRenameOutline: ImageVector? = null
