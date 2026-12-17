package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FileDownloadOff: ImageVector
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
                moveTo(18f, 15.17f)
                verticalLineTo(15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.17f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(-2.59f, -2.58f)
                lineTo(17f, 11f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(14f, 11.17f)
                lineToRelative(1.41f, 1.42f)
                close()
                moveTo(13f, 10.17f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4.17f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(8.19f, 11.02f)
                lineToRelative(-1.78f, -1.78f)
                lineToRelative(-16.6f, -16.6f)
                lineToRelative(-1.42f, 1.41f)
                lineToRelative(6.19f, 6.19f)
                lineTo(7f, 11f)
                lineToRelative(5f, 5f)
                lineToRelative(0.59f, -0.59f)
                lineTo(15.17f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(11.17f)
                lineToRelative(2.61f, 2.61f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _FileDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileDownloadOff: ImageVector? = null
