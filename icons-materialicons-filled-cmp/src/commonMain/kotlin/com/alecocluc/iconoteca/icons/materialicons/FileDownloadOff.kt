package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FileDownloadOff: ImageVector
    get() {
        if (_FileDownloadOff != null) {
            return _FileDownloadOff!!
        }
        _FileDownloadOff = ImageVector.Builder(
            name = "FileDownloadOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 6.17f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                lineToRelative(-3.59f, 3.59f)
                lineTo(9f, 6.17f)
                close()
                moveToRelative(12.19f, 15.02f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(6.17f, 9f)
                horizontalLineTo(5f)
                lineToRelative(7f, 7f)
                lineToRelative(0.59f, -0.59f)
                lineTo(15.17f, 18f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12.17f)
                lineToRelative(2.61f, 2.61f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _FileDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileDownloadOff: ImageVector? = null
