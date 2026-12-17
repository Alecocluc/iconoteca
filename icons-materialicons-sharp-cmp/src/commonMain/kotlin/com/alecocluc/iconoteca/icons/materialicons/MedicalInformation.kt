package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.MedicalInformation: ImageVector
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
            ) {
                moveTo(22f, 7f)
                horizontalLineToRelative(-7f)
                verticalLineTo(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(20f)
                verticalLineTo(7f)
                close()
                moveTo(11f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 12f)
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
