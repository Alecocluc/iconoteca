package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MonochromePhotos: ImageVector
    get() {
        if (_MonochromePhotos != null) {
            return _MonochromePhotos!!
        }
        _MonochromePhotos = ImageVector.Builder(
            name = "MonochromePhotos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 18f)
                verticalLineToRelative(-1.8f)
                curveToRelative(-1.8f, 0f, -3.2f, -1.4f, -3.2f, -3.2f)
                reflectiveCurveToRelative(1.4f, -3.2f, 3.2f, -3.2f)
                verticalLineTo(8f)
                curveToRelative(-2.8f, 0f, -5f, 2.2f, -5f, 5f)
                reflectiveCurveToRelative(2.2f, 5f, 5f, 5f)
                close()
                moveToRelative(5f, -5f)
                curveToRelative(0f, 2.8f, -2.2f, 5f, -5f, 5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(1f)
                curveToRelative(2.8f, 0f, 5f, 2.2f, 5f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 21f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-3.2f)
                lineTo(15f, 3f)
                horizontalLineTo(9f)
                lineTo(7.2f, 5f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(8f, -13f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-1f)
                curveToRelative(-2.8f, 0f, -5f, -2.2f, -5f, -5f)
                reflectiveCurveToRelative(2.2f, -5f, 5f, -5f)
                close()
                moveToRelative(3.2f, 5f)
                curveToRelative(0f, 1.8f, -1.4f, 3.2f, -3.2f, 3.2f)
                verticalLineTo(18f)
                curveToRelative(2.8f, 0f, 5f, -2.2f, 5f, -5f)
                reflectiveCurveToRelative(-2.2f, -5f, -5f, -5f)
                verticalLineToRelative(1.8f)
                curveToRelative(1.8f, 0f, 3.2f, 1.4f, 3.2f, 3.2f)
                close()
                moveToRelative(-6.4f, 0f)
                curveToRelative(0f, 1.8f, 1.4f, 3.2f, 3.2f, 3.2f)
                verticalLineTo(9.8f)
                curveToRelative(-1.8f, 0f, -3.2f, 1.4f, -3.2f, 3.2f)
                close()
            }
        }.build()
        return _MonochromePhotos!!
    }

@Suppress("ObjectPropertyName")
private var _MonochromePhotos: ImageVector? = null
