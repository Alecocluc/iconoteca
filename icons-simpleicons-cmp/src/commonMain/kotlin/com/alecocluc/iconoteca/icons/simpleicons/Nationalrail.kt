package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nationalrail: ImageVector
    get() {
        if (_Nationalrail != null) {
            return _Nationalrail!!
        }
        _Nationalrail = ImageVector.Builder(
            name = "Nationalrail",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                curveTo(0f, 5.373f, 5.372f, 0f, 12f, 0f)
                curveToRelative(6.627f, 0f, 11.999f, 5.373f, 11.999f, 12f)
                curveToRelative(0f, 6.628f, -5.372f, 12f, -11.999f, 12f)
                curveToRelative(-6.628f, 0f, -12f, -5.372f, -12f, -12f)
                close()
                moveToRelative(6.195f, -5.842f)
                lineToRelative(6.076f, 2.794f)
                horizontalLineTo(2.835f)
                verticalLineToRelative(1.884f)
                horizontalLineToRelative(9.499f)
                lineToRelative(-4.616f, 2.246f)
                horizontalLineTo(2.835f)
                verticalLineToRelative(1.868f)
                horizontalLineToRelative(4.883f)
                lineToRelative(5.778f, 2.795f)
                horizontalLineToRelative(4.333f)
                lineToRelative(-6.092f, -2.795f)
                horizontalLineToRelative(9.469f)
                verticalLineToRelative(-1.868f)
                horizontalLineToRelative(-9.453f)
                lineToRelative(4.616f, -2.246f)
                horizontalLineToRelative(4.837f)
                verticalLineTo(8.952f)
                horizontalLineToRelative(-4.868f)
                lineToRelative(-5.777f, -2.794f)
                horizontalLineTo(6.195f)
            }
        }.build()
        return _Nationalrail!!
    }

@Suppress("ObjectPropertyName")
private var _Nationalrail: ImageVector? = null
