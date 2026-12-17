package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MedicalInformation: ImageVector
    get() {
        if (_MedicalInformation != null) {
            return _MedicalInformation!!
        }
        _MedicalInformation = ImageVector.Builder(
            name = "MedicalInformation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15f, 9f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-4f, 7f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(6f, 1.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(2f, -3f)
                horizontalLineToRelative(-6f)
                verticalLineTo(13f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 7f)
                horizontalLineToRelative(-5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-9f, -3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(9f, 16f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(-9f, -4f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(2f, -1.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 3f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _MedicalInformation!!
    }

@Suppress("ObjectPropertyName")
private var _MedicalInformation: ImageVector? = null
