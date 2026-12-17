package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RMobiledata: ImageVector
    get() {
        if (_RMobiledata != null) {
            return _RMobiledata!!
        }
        _RMobiledata = ImageVector.Builder(
            name = "RMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.8f, 7.2f)
                lineTo(9f, 10f)
                horizontalLineTo(7f)
                lineTo(5.87f, 7.33f)
                horizontalLineTo(4f)
                verticalLineTo(10f)
                horizontalLineTo(2f)
                verticalLineTo(2f)
                horizontalLineToRelative(5f)
                curveToRelative(1.13f, 0f, 2f, 0.87f, 2f, 2f)
                verticalLineToRelative(1.33f)
                curveToRelative(0f, 0.8f, -0.53f, 1.54f, -1.2f, 1.87f)
                close()
                moveTo(7f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.33f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _RMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _RMobiledata: ImageVector? = null
