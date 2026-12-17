package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WbTwilight: ImageVector
    get() {
        if (_WbTwilight != null) {
            return _WbTwilight!!
        }
        _WbTwilight = ImageVector.Builder(
            name = "WbTwilight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.955f, 8.662f)
                lineToRelative(2.12f, -2.122f)
                lineToRelative(1.416f, 1.414f)
                lineToRelative(-2.121f, 2.122f)
                close()
                moveTo(2f, 18f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(9f, -14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(3.543f, 7.925f)
                lineTo(4.957f, 6.51f)
                lineToRelative(2.121f, 2.12f)
                lineToRelative(-1.414f, 1.415f)
                close()
                moveTo(5f, 16f)
                horizontalLineToRelative(14f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                reflectiveCurveToRelative(-7f, 3.13f, -7f, 7f)
                close()
            }
        }.build()
        return _WbTwilight!!
    }

@Suppress("ObjectPropertyName")
private var _WbTwilight: ImageVector? = null
