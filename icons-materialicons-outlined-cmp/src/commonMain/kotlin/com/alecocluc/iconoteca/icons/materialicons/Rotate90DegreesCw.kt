package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Rotate90DegreesCw: ImageVector
    get() {
        if (_Rotate90DegreesCw != null) {
            return _Rotate90DegreesCw!!
        }
        _Rotate90DegreesCw = ImageVector.Builder(
            name = "Rotate90DegreesCw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 13f)
                arcToRelative(9f, 9f, 0f, false, false, 13.79f, 7.62f)
                lineToRelative(-1.46f, -1.46f)
                curveToRelative(-0.99f, 0.53f, -2.13f, 0.84f, -3.33f, 0.84f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                reflectiveCurveToRelative(3.14f, -7f, 7f, -7f)
                horizontalLineToRelative(0.17f)
                lineTo(9.59f, 7.59f)
                lineTo(11f, 9f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-1.42f, 1.41f)
                lineTo(11.17f, 4f)
                horizontalLineTo(11f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                close()
                moveToRelative(9f, 0f)
                lineToRelative(6f, 6f)
                lineToRelative(6f, -6f)
                lineToRelative(-6f, -6f)
                lineToRelative(-6f, 6f)
                close()
                moveToRelative(6f, 3.17f)
                lineTo(13.83f, 13f)
                lineTo(17f, 9.83f)
                lineTo(20.17f, 13f)
                lineTo(17f, 16.17f)
                close()
            }
        }.build()
        return _Rotate90DegreesCw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCw: ImageVector? = null
