package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FontDownloadOff: ImageVector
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
                lineToRelative(0.2f, -0.52f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, 2.9f, 0f)
                lineToRelative(2.17f, 5.79f)
                lineTo(22f, 19.17f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4.83f)
                lineToRelative(5.52f, 5.52f)
                close()
                moveToRelative(10.84f, 15.09f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-0.61f, -0.61f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(4.83f)
                lineToRelative(-0.61f, -0.61f)
                arcTo(0.996f, 0.996f, 0f, true, true, 2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.03f, 0.01f, 1.42f)
                close()
                moveToRelative(-9.09f, -7.68f)
                lineToRelative(-3.3f, -3.3f)
                lineToRelative(-1.9f, 5.07f)
                curveToRelative(-0.23f, 0.63f, 0.23f, 1.3f, 0.9f, 1.3f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.41f, 0f, 0.77f, -0.26f, 0.9f, -0.64f)
                lineToRelative(0.86f, -2.43f)
                horizontalLineToRelative(2.53f)
                close()
            }
        }.build()
        return _FontDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownloadOff: ImageVector? = null
