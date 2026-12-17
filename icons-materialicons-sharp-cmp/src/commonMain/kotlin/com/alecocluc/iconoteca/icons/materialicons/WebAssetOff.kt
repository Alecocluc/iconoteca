package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WebAssetOff: ImageVector
    get() {
        if (_WebAssetOff != null) {
            return _WebAssetOff!!
        }
        _WebAssetOff = ImageVector.Builder(
            name = "WebAssetOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(22f)
                verticalLineToRelative(15.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(8f)
                horizontalLineToRelative(-9.17f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(13.66f, 19.31f)
                lineTo(17.17f, 20f)
                horizontalLineTo(2f)
                verticalLineTo(4.83f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(15.17f, 18f)
                lineToRelative(-10f, -10f)
                horizontalLineTo(4f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(11.17f)
                close()
            }
        }.build()
        return _WebAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _WebAssetOff: ImageVector? = null
