package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qwiklabs: ImageVector
    get() {
        if (_Qwiklabs != null) {
            return _Qwiklabs!!
        }
        _Qwiklabs = ImageVector.Builder(
            name = "Qwiklabs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.346f, 18.205f)
                arcTo(6.464f, 6.464f, 0f, false, false, 12f, 5.72f)
                arcToRelative(6.462f, 6.462f, 0f, false, false, -2.346f, 12.485f)
                arcToRelative(0.69f, 0.69f, 0f, false, false, 0.961f, -0.623f)
                verticalLineToRelative(-5.4f)
                arcToRelative(1.385f, 1.385f, 0f, true, true, 2.77f, 0f)
                verticalLineToRelative(5.4f)
                arcToRelative(0.692f, 0.692f, 0f, false, false, 0.961f, 0.623f)
                close()
                moveToRelative(0.809f, 5.558f)
                curveTo(20.252f, 22.378f, 24f, 17.718f, 24f, 12.182f)
                curveToRelative(0f, -6.627f, -5.373f, -12f, -12f, -12f)
                reflectiveCurveToRelative(-12f, 5.373f, -12f, 12f)
                curveToRelative(0f, 5.536f, 3.748f, 10.196f, 8.845f, 11.581f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0.049f, 0.013f)
                lineToRelative(0.059f, 0.016f)
                lineToRelative(0.001f, -0.002f)
                arcToRelative(1.385f, 1.385f, 0f, false, false, 0.635f, -2.695f)
                arcToRelative(9.231f, 9.231f, 0f, true, true, 4.824f, -0.001f)
                arcToRelative(1.385f, 1.385f, 0f, false, false, 0.635f, 2.695f)
                lineToRelative(0.001f, 0.002f)
                lineToRelative(0.059f, -0.016f)
                lineToRelative(0.049f, -0.013f)
                close()
            }
        }.build()
        return _Qwiklabs!!
    }

@Suppress("ObjectPropertyName")
private var _Qwiklabs: ImageVector? = null
