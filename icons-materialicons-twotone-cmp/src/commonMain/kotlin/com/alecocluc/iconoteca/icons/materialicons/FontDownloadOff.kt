package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FontDownloadOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(10.35f, 7.52f)
                lineTo(10.92f, 6f)
                horizontalLineToRelative(2.14f)
                lineToRelative(2.55f, 6.79f)
                lineTo(20f, 17.17f)
                verticalLineTo(4f)
                horizontalLineTo(6.83f)
                lineToRelative(3.52f, 3.52f)
                close()
                moveToRelative(2.23f, 2.23f)
                lineToRelative(-0.54f, -1.52f)
                horizontalLineToRelative(-0.1f)
                lineToRelative(-0.23f, 0.66f)
                lineToRelative(0.87f, 0.86f)
                close()
                moveTo(17.17f, 20f)
                lineToRelative(-5.07f, -5.07f)
                horizontalLineTo(9.58f)
                lineTo(8.49f, 18f)
                horizontalLineTo(6.41f)
                lineToRelative(2.39f, -6.37f)
                lineTo(4f, 6.83f)
                verticalLineTo(20f)
                horizontalLineToRelative(13.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.83f, 2f)
                horizontalLineTo(20f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(15.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(4f)
                horizontalLineTo(6.83f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(6.09f, 4f)
                lineToRelative(-0.57f, 1.52f)
                lineToRelative(1.36f, 1.36f)
                lineToRelative(0.23f, -0.66f)
                horizontalLineToRelative(0.1f)
                lineToRelative(0.54f, 1.52f)
                lineToRelative(3.04f, 3.04f)
                lineTo(13.07f, 6f)
                horizontalLineToRelative(-2.15f)
                close()
                moveToRelative(9.57f, 17.31f)
                lineTo(19.17f, 22f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(4.83f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(17.17f, 20f)
                lineToRelative(-5.07f, -5.07f)
                horizontalLineTo(9.58f)
                lineTo(8.49f, 18f)
                horizontalLineTo(6.41f)
                lineToRelative(2.39f, -6.37f)
                lineTo(4f, 6.83f)
                verticalLineTo(20f)
                horizontalLineToRelative(13.17f)
                close()
            }
        }.build()
        return _FontDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownloadOff: ImageVector? = null
