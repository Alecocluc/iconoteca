package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DataThresholding: ImageVector
    get() {
        if (_DataThresholding != null) {
            return _DataThresholding!!
        }
        _DataThresholding = ImageVector.Builder(
            name = "DataThresholding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 19f)
                verticalLineToRelative(-1.73f)
                lineTo(17.27f, 19f)
                close()
                moveTo(5f, 17.72f)
                lineTo(6.72f, 16f)
                horizontalLineToRelative(2.12f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(1.83f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(2.12f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(1.62f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(2.12f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(1.62f)
                lineToRelative(3f, -3f)
                horizontalLineTo(19f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(12.72f)
                close()
                moveToRelative(5.67f, -9.55f)
                lineToRelative(2f, 2f)
                lineToRelative(3.67f, -3.67f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12.67f, 13f)
                lineToRelative(-2f, -2f)
                lineToRelative(-3f, 3f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.41f, -4.42f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(-1.73f)
                lineTo(19f, 17.27f)
                verticalLineTo(19f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(-0.85f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(-1.62f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(-2.12f)
                lineToRelative(-3f, 3f)
                horizontalLineTo(9.8f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(-2.12f)
                lineToRelative(-3f, 3f)
                horizontalLineTo(5.84f)
                lineToRelative(3f, -3f)
                horizontalLineTo(6.72f)
                lineTo(5f, 17.72f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.67f, 11f)
                lineToRelative(2f, 2f)
                lineToRelative(5.08f, -5.09f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-3.67f, 3.67f)
                lineToRelative(-2f, -2f)
                lineToRelative(-4.42f, 4.42f)
                lineTo(7.66f, 14f)
                close()
            }
        }.build()
        return _DataThresholding!!
    }

@Suppress("ObjectPropertyName")
private var _DataThresholding: ImageVector? = null
