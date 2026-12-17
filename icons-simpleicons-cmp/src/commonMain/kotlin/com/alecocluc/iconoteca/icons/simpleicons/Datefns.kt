package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datefns: ImageVector
    get() {
        if (_Datefns != null) {
            return _Datefns!!
        }
        _Datefns = ImageVector.Builder(
            name = "Datefns",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.065f, 6.534f)
                curveTo(0.355f, 8.246f, 0f, 10.068f, 0f, 11.999f)
                curveToRelative(0f, 1.932f, 0.355f, 3.754f, 1.065f, 5.466f)
                arcToRelative(13.768f, 13.768f, 0f, false, false, 3.068f, 4.549f)
                horizontalLineToRelative(2.685f)
                curveToRelative(-2.784f, -2.756f, -4.176f, -6.094f, -4.176f, -10.015f)
                curveToRelative(0f, -3.92f, 1.392f, -7.258f, 4.176f, -10.014f)
                horizontalLineTo(4.133f)
                arcToRelative(13.768f, 13.768f, 0f, false, false, -3.068f, 4.549f)
                close()
                moveToRelative(21.869f, 10.931f)
                curveToRelative(0.71f, -1.712f, 1.066f, -3.534f, 1.066f, -5.466f)
                curveToRelative(0f, -1.931f, -0.356f, -3.753f, -1.066f, -5.465f)
                arcToRelative(13.768f, 13.768f, 0f, false, false, -3.068f, -4.549f)
                horizontalLineToRelative(-2.685f)
                curveToRelative(2.784f, 2.756f, 4.176f, 6.094f, 4.176f, 10.014f)
                curveToRelative(0f, 3.921f, -1.392f, 7.259f, -4.176f, 10.015f)
                horizontalLineToRelative(2.685f)
                arcToRelative(13.768f, 13.768f, 0f, false, false, 3.068f, -4.549f)
                close()
                moveTo(11.63f, 3.299f)
                horizontalLineTo(9.854f)
                verticalLineToRelative(10.21f)
                horizontalLineToRelative(1.776f)
                verticalLineToRelative(-0.033f)
                lineToRelative(7.218f, -7.218f)
                lineToRelative(-1.151f, -1.151f)
                lineToRelative(-6.067f, 6.067f)
                verticalLineTo(3.299f)
                close()
            }
        }.build()
        return _Datefns!!
    }

@Suppress("ObjectPropertyName")
private var _Datefns: ImageVector? = null
