package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.VideogameAssetOff: ImageVector
    get() {
        if (_VideogameAssetOff != null) {
            return _VideogameAssetOff!!
        }
        _VideogameAssetOff = ImageVector.Builder(
            name = "VideogameAssetOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(3.3f, 6.13f)
                curveTo(2.54f, 6.41f, 2f, 7.15f, 2f, 8f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(11.17f)
                lineToRelative(4.61f, 4.61f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(9f, 13f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.83f)
                lineTo(10.17f, 13f)
                horizontalLineTo(9f)
                close()
                moveToRelative(11.7f, 4.87f)
                curveToRelative(0.76f, -0.28f, 1.3f, -1.02f, 1.3f, -1.87f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8.83f)
                lineTo(20.7f, 17.87f)
                close()
                moveTo(17.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _VideogameAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideogameAssetOff: ImageVector? = null
