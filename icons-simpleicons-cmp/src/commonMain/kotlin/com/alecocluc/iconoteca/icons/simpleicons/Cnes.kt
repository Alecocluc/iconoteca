package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cnes: ImageVector
    get() {
        if (_Cnes != null) {
            return _Cnes!!
        }
        _Cnes = ImageVector.Builder(
            name = "Cnes",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.173f, 0f)
                horizontalLineToRelative(0.9531f)
                verticalLineTo(13.7978f)
                curveToRelative(0f, 2.8809f, 3.6823f, 8.7293f, 9.7256f, 4.8304f)
                lineToRelative(0.1227f, -0.0684f)
                curveTo(19.6214f, 21.7444f, 16.2555f, 24f, 12.3174f, 24f)
                curveTo(7.1854f, 24f, 3.025f, 20.1694f, 3.025f, 15.444f)
                curveToRelative(0f, -4.0457f, 3.0498f, -7.4356f, 7.148f, -8.327f)
                verticalLineTo(0f)
                close()
                moveToRelative(10.3989f, 11.5108f)
                curveToRelative(-1.5249f, -2.7076f, -4.5751f, -4.5697f, -8.1029f, -4.6216f)
                curveToRelative(-0.0643f, 1.1076f, 0.8245f, 7.1347f, 4.9603f, 7.4718f)
                curveToRelative(1.0779f, 0.0879f, 3.84f, -0.5495f, 3.1426f, -2.8502f)
                close()
            }
        }.build()
        return _Cnes!!
    }

@Suppress("ObjectPropertyName")
private var _Cnes: ImageVector? = null
