package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PersonPin: ImageVector
    get() {
        if (_PersonPin != null) {
            return _PersonPin!!
        }
        _PersonPin = ImageVector.Builder(
            name = "PersonPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                curveToRelative(0f, 4.17f, 2.84f, 7.67f, 6.69f, 8.69f)
                lineTo(12f, 22f)
                lineToRelative(2.31f, -2.31f)
                curveTo(18.16f, 18.67f, 21f, 15.17f, 21f, 11f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(1.66f, 0f, 3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                close()
                moveToRelative(0f, 14.3f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, -6f, -3.22f)
                curveToRelative(0.03f, -1.99f, 4f, -3.08f, 6f, -3.08f)
                curveToRelative(1.99f, 0f, 5.97f, 1.09f, 6f, 3.08f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, -6f, 3.22f)
                close()
            }
        }.build()
        return _PersonPin!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPin: ImageVector? = null
