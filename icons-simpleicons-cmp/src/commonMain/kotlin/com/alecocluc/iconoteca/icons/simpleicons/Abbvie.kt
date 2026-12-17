package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Abbvie: ImageVector
    get() {
        if (_Abbvie != null) {
            return _Abbvie!!
        }
        _Abbvie = ImageVector.Builder(
            name = "Abbvie",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.186f, 20.17f)
                curveToRelative(-1.533f, 0f, -2.14f, -0.612f, -2.347f, -1.838f)
                lineToRelative(-0.406f, -1.74f)
                curveToRelative(-0.413f, 0.72f, -2.453f, 3.579f, -6.945f, 3.579f)
                horizontalLineTo(8.89f)
                curveTo(1.94f, 20.17f, 0f, 15.467f, 0f, 12f)
                curveToRelative(0f, -3.885f, 2.347f, -8.17f, 8.884f, -8.17f)
                horizontalLineToRelative(4.905f)
                curveToRelative(5.005f, 0f, 7.759f, 2.853f, 8.372f, 6.431f)
                curveToRelative(0.512f, 2.96f, 1.839f, 9.91f, 1.839f, 9.91f)
                close()
                moveTo(13.076f, 6.378f)
                horizontalLineToRelative(-3.88f)
                curveToRelative(-4.698f, 0f, -6.231f, 2.965f, -6.231f, 5.623f)
                curveToRelative(0f, 2.653f, 1.533f, 5.618f, 6.236f, 5.618f)
                horizontalLineToRelative(3.875f)
                curveToRelative(4.904f, 0f, 6.236f, -3.065f, 6.236f, -5.618f)
                curveToRelative(0f, -2.246f, -1.231f, -5.618f, -6.236f, -5.618f)
                close()
            }
        }.build()
        return _Abbvie!!
    }

@Suppress("ObjectPropertyName")
private var _Abbvie: ImageVector? = null
