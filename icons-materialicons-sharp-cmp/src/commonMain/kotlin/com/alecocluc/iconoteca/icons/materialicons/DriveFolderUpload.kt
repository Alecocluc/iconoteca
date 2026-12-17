package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DriveFolderUpload: ImageVector
    get() {
        if (_DriveFolderUpload != null) {
            return _DriveFolderUpload!!
        }
        _DriveFolderUpload = ImageVector.Builder(
            name = "DriveFolderUpload",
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
                moveToRelative(-9f, 7f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8f)
                lineToRelative(4.01f, -4f)
                lineTo(16f, 13f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _DriveFolderUpload!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFolderUpload: ImageVector? = null
