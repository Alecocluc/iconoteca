package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FontDownloadOff: ImageVector
    get() {
        if (_FontDownloadOff != null) {
            return _FontDownloadOff!!
        }
        _FontDownloadOff = ImageVector.Builder(
            name = "FontDownloadOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.58f, 9.75f)
                lineToRelative(-0.87f, -0.87f)
                lineToRelative(0.23f, -0.66f)
                horizontalLineToRelative(0.1f)
                lineToRelative(0.54f, 1.53f)
                close()
                moveToRelative(-2.23f, -2.23f)
                lineTo(10.92f, 6f)
                horizontalLineToRelative(2.14f)
                lineToRelative(2.55f, 6.79f)
                lineTo(22f, 19.17f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4.83f)
                lineToRelative(5.52f, 5.52f)
                close()
                moveToRelative(10.14f, 15.79f)
                lineTo(19.17f, 22f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(4.83f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveToRelative(-8.39f, -8.38f)
                lineToRelative(-3.3f, -3.3f)
                lineTo(6.41f, 18f)
                horizontalLineToRelative(2.08f)
                lineToRelative(1.09f, -3.07f)
                horizontalLineToRelative(2.52f)
                close()
            }
        }.build()
        return _FontDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownloadOff: ImageVector? = null
