package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VideogameAssetOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveToRelative(10.83f, 8f)
                lineToRelative(8f, 8f)
                horizontalLineTo(20f)
                verticalLineTo(8f)
                horizontalLineToRelative(-9.17f)
                close()
                moveToRelative(6.67f, 4f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(16.67f, 9f, 17.5f, 9f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(-4.33f, 4f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.83f)
                lineTo(5.17f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(9.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(-6.67f, -1f)
                horizontalLineTo(20f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(1.87f, 1.87f)
                curveToRelative(0.75f, -0.29f, 1.3f, -1.02f, 1.3f, -1.87f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8.83f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(8.95f, 14.61f)
                lineTo(15.17f, 18f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.85f, 0.55f, -1.58f, 1.3f, -1.87f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveTo(13.17f, 16f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.83f)
                lineTo(5.17f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(9.17f)
                close()
            }
        }.build()
        return _VideogameAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideogameAssetOff: ImageVector? = null
