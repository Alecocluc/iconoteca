package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CameraEnhance: ImageVector
    get() {
        if (_CameraEnhance != null) {
            return _CameraEnhance!!
        }
        _CameraEnhance = ImageVector.Builder(
            name = "CameraEnhance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.83f, 5f)
                lineTo(15f, 3f)
                horizontalLineTo(9f)
                lineTo(7.17f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5.17f)
                close()
                moveTo(12f, 18f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
                moveToRelative(0f, -9f)
                lineToRelative(-1.25f, 2.75f)
                lineTo(8f, 13f)
                lineToRelative(2.75f, 1.25f)
                lineTo(12f, 17f)
                lineToRelative(1.25f, -2.75f)
                lineTo(16f, 13f)
                lineToRelative(-2.75f, -1.25f)
                close()
            }
        }.build()
        return _CameraEnhance!!
    }

@Suppress("ObjectPropertyName")
private var _CameraEnhance: ImageVector? = null
