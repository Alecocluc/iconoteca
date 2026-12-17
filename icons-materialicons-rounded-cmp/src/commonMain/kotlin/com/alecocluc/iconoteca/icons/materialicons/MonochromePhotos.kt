package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MonochromePhotos: ImageVector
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
            ) {
                moveTo(20f, 5f)
                horizontalLineToRelative(-3.2f)
                lineToRelative(-1.2f, -1.34f)
                curveToRelative(-0.38f, -0.42f, -0.92f, -0.66f, -1.49f, -0.66f)
                horizontalLineTo(9.89f)
                curveToRelative(-0.57f, 0f, -1.11f, 0.24f, -1.49f, 0.66f)
                lineTo(7.2f, 5f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 13f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-1f)
                curveToRelative(-2.8f, 0f, -5f, -2.2f, -5f, -5f)
                reflectiveCurveToRelative(2.2f, -5f, 5f, -5f)
                verticalLineTo(7f)
                horizontalLineToRelative(7f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(-3f, -5f)
                curveToRelative(0f, -2.8f, -2.2f, -5f, -5f, -5f)
                verticalLineToRelative(1.8f)
                curveToRelative(1.8f, 0f, 3.2f, 1.4f, 3.2f, 3.2f)
                reflectiveCurveToRelative(-1.4f, 3.2f, -3.2f, 3.2f)
                verticalLineTo(18f)
                curveToRelative(2.8f, 0f, 5f, -2.2f, 5f, -5f)
                close()
                moveToRelative(-8.2f, 0f)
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
