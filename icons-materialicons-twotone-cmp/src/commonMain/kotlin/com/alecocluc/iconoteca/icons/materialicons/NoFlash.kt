package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NoFlash: ImageVector
    get() {
        if (_NoFlash != null) {
            return _NoFlash!!
        }
        _NoFlash = ImageVector.Builder(
            name = "NoFlash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(13.42f, 16.24f)
                lineToRelative(2.55f, 2.55f)
                lineToRelative(-0.01f, 1.21f)
                horizontalLineTo(4f)
                verticalLineToRelative(-8.6f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.59f, -0.65f)
                lineToRelative(0.15f, -0.16f)
                lineToRelative(1.5f, 1.5f)
                arcTo(3.486f, 3.486f, 0f, false, false, 6.5f, 15.5f)
                curveToRelative(0f, 1.93f, 1.57f, 3.5f, 3.5f, 3.5f)
                curveToRelative(1.68f, 0f, 3.07f, -1.18f, 3.42f, -2.76f)
                close()
                moveTo(16f, 13.17f)
                verticalLineTo(11.4f)
                horizontalLineToRelative(-1.77f)
                lineTo(16f, 13.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.4f, 5.6f)
                horizontalLineTo(22f)
                lineTo(19f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                lineToRelative(-1.6f, 3.6f)
                close()
                moveTo(16f, 11.4f)
                verticalLineToRelative(1.77f)
                lineToRelative(2f, 2f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.88f, -0.72f, -1.6f, -1.6f, -1.6f)
                horizontalLineToRelative(-2.54f)
                lineTo(12.58f, 8f)
                horizontalLineToRelative(-1.75f)
                lineToRelative(3.4f, 3.4f)
                horizontalLineTo(16f)
                close()
                moveToRelative(1.97f, 6.57f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineToRelative(5.66f, 5.66f)
                lineToRelative(-0.21f, 0.23f)
                horizontalLineTo(3.6f)
                curveToRelative(-0.88f, 0f, -1.6f, 0.72f, -1.6f, 1.6f)
                verticalLineToRelative(9.4f)
                curveToRelative(0f, 0.88f, 0.72f, 1.6f, 1.6f, 1.6f)
                horizontalLineToRelative(12.8f)
                curveToRelative(0.75f, 0f, 1.38f, -0.52f, 1.55f, -1.22f)
                lineToRelative(2.54f, 2.54f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-3.93f, -3.94f)
                close()
                moveTo(11.5f, 15.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(9.17f, 14f, 10f, 14f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveToRelative(4.46f, 4.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-8.6f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.59f, -0.65f)
                lineToRelative(0.15f, -0.16f)
                lineToRelative(1.5f, 1.5f)
                arcTo(3.486f, 3.486f, 0f, false, false, 6.5f, 15.5f)
                curveToRelative(0f, 1.93f, 1.57f, 3.5f, 3.5f, 3.5f)
                curveToRelative(1.68f, 0f, 3.07f, -1.18f, 3.42f, -2.76f)
                lineToRelative(2.55f, 2.55f)
                lineToRelative(-0.01f, 1.21f)
                close()
            }
        }.build()
        return _NoFlash!!
    }

@Suppress("ObjectPropertyName")
private var _NoFlash: ImageVector? = null
