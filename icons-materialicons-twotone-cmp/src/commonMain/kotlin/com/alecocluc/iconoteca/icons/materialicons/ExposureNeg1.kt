package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ExposureNeg1: ImageVector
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
                moveTo(19f, 18f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.3f)
                lineTo(14f, 6.7f)
                verticalLineToRelative(1.7f)
                lineToRelative(3f, -1.02f)
                verticalLineTo(18f)
                close()
                moveTo(4f, 11f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _ExposureNeg1!!
    }

@Suppress("ObjectPropertyName")
private var _ExposureNeg1: ImageVector? = null
