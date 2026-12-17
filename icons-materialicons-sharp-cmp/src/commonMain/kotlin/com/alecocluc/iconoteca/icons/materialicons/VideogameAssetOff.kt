package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.VideogameAssetOff: ImageVector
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
                moveTo(20.83f, 18f)
                horizontalLineTo(22f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                lineToRelative(12f, 12f)
                close()
                moveTo(17.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(3.69f, 12.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(3.17f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(13.17f)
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
            }
        }.build()
        return _VideogameAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideogameAssetOff: ImageVector? = null
