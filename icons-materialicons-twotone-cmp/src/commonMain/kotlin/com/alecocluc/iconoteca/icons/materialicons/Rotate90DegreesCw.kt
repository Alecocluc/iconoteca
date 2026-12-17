package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Rotate90DegreesCw: ImageVector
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
                moveTo(4.64f, 19.37f)
                curveToRelative(3.03f, 3.03f, 7.67f, 3.44f, 11.15f, 1.25f)
                lineToRelative(-1.46f, -1.46f)
                curveToRelative(-2.66f, 1.43f, -6.04f, 1.03f, -8.28f, -1.21f)
                arcToRelative(7.007f, 7.007f, 0f, false, true, 0f, -9.9f)
                curveTo(7.42f, 6.69f, 9.21f, 6.03f, 11f, 6.03f)
                verticalLineTo(9f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(3.01f)
                curveToRelative(-2.3f, 0f, -4.61f, 0.87f, -6.36f, 2.63f)
                curveToRelative(-3.52f, 3.51f, -3.52f, 9.21f, 0f, 12.73f)
                close()
                moveTo(11f, 13f)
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
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(13.817f, 12.995f)
                lineToRelative(3.175f, -3.175f)
                lineToRelative(3.175f, 3.175f)
                lineToRelative(-3.175f, 3.174f)
                close()
            }
        }.build()
        return _Rotate90DegreesCw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCw: ImageVector? = null
