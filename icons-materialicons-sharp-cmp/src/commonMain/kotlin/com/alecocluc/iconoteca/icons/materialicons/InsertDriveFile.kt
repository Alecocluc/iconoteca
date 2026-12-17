package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.InsertDriveFile: ImageVector
    get() {
        if (_InsertDriveFile != null) {
            return _InsertDriveFile!!
        }
        _InsertDriveFile = ImageVector.Builder(
            name = "InsertDriveFile",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.01f, 2f)
                lineTo(4f, 22f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                lineToRelative(-6f, -6f)
                horizontalLineTo(4.01f)
                close()
                moveTo(13f, 9f)
                verticalLineTo(3.5f)
                lineTo(18.5f, 9f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _InsertDriveFile!!
    }

@Suppress("ObjectPropertyName")
private var _InsertDriveFile: ImageVector? = null
