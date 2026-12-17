package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ExposureNeg1: ImageVector
    get() {
        if (_ExposureNeg1 != null) {
            return _ExposureNeg1!!
        }
        _ExposureNeg1 = ImageVector.Builder(
            name = "ExposureNeg1",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(15f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7.38f)
                lineTo(14f, 8.4f)
                verticalLineTo(6.7f)
                lineTo(18.7f, 5f)
                horizontalLineToRelative(0.3f)
                verticalLineToRelative(13f)
                close()
            }
        }.build()
        return _ExposureNeg1!!
    }

@Suppress("ObjectPropertyName")
private var _ExposureNeg1: ImageVector? = null
