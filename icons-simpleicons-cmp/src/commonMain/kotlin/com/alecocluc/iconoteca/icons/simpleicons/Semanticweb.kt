package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Semanticweb: ImageVector
    get() {
        if (_Semanticweb != null) {
            return _Semanticweb!!
        }
        _Semanticweb = ImageVector.Builder(
            name = "Semanticweb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.602f, 0f)
                reflectiveCurveToRelative(-1.524f, 5.809f, -8.516f, 2.658f)
                curveToRelative(-0.776f, -0.35f, -0.954f, -0.444f, -0.982f, -0.469f)
                lineTo(2.074f, 6.301f)
                lineToRelative(10.043f, 4.896f)
                reflectiveCurveToRelative(0.776f, -0.326f, 2.026f, -0.933f)
                curveTo(20.273f, 7.287f, 21.602f, 0f, 21.602f, 0f)
                close()
                moveTo(1.59f, 8.486f)
                verticalLineToRelative(10.448f)
                lineTo(10.947f, 24f)
                verticalLineTo(13.242f)
                lineTo(1.59f, 8.486f)
                close()
                moveToRelative(20.82f, 0f)
                lineToRelative(-9.357f, 4.756f)
                verticalLineTo(24f)
                lineToRelative(9.357f, -5.066f)
                verticalLineTo(8.486f)
                close()
            }
        }.build()
        return _Semanticweb!!
    }

@Suppress("ObjectPropertyName")
private var _Semanticweb: ImageVector? = null
