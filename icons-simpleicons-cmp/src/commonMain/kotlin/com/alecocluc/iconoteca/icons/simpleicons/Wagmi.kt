package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wagmi: ImageVector
    get() {
        if (_Wagmi != null) {
            return _Wagmi!!
        }
        _Wagmi = ImageVector.Builder(
            name = "Wagmi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.7391f, 13.2065f)
                curveToRelative(0f, 0.7564f, 0.6132f, 1.3696f, 1.3696f, 1.3696f)
                horizontalLineToRelative(2.7391f)
                curveToRelative(0.7564f, 0f, 1.3696f, -0.6132f, 1.3696f, -1.3696f)
                verticalLineTo(7.7283f)
                curveToRelative(0f, -0.7564f, 0.6132f, -1.3696f, 1.3696f, -1.3696f)
                reflectiveCurveToRelative(1.3695f, 0.6132f, 1.3695f, 1.3696f)
                verticalLineToRelative(5.4782f)
                curveToRelative(0f, 0.7564f, 0.6132f, 1.3696f, 1.3696f, 1.3696f)
                horizontalLineToRelative(2.7391f)
                curveToRelative(0.7564f, 0f, 1.3696f, -0.6132f, 1.3696f, -1.3696f)
                verticalLineTo(7.7283f)
                curveToRelative(0f, -0.7564f, 0.6131f, -1.3696f, 1.3695f, -1.3696f)
                reflectiveCurveToRelative(1.3696f, 0.6132f, 1.3696f, 1.3696f)
                verticalLineToRelative(8.2174f)
                curveToRelative(0f, 0.7564f, -0.6132f, 1.3695f, -1.3696f, 1.3695f)
                horizontalLineTo(1.3696f)
                curveTo(0.6132f, 17.3152f, 0f, 16.7021f, 0f, 15.9457f)
                verticalLineTo(7.7283f)
                curveToRelative(0f, -0.7564f, 0.6132f, -1.3696f, 1.3696f, -1.3696f)
                reflectiveCurveToRelative(1.3695f, 0.6132f, 1.3695f, 1.3696f)
                close()
                moveToRelative(19.4348f, 4.4348f)
                curveToRelative(1.0085f, 0f, 1.8261f, -0.8176f, 1.8261f, -1.826f)
                curveToRelative(0f, -1.0086f, -0.8176f, -1.8262f, -1.826f, -1.8262f)
                curveToRelative(-1.0086f, 0f, -1.8262f, 0.8176f, -1.8262f, 1.8261f)
                curveToRelative(0f, 1.0085f, 0.8176f, 1.826f, 1.8261f, 1.826f)
                close()
            }
        }.build()
        return _Wagmi!!
    }

@Suppress("ObjectPropertyName")
private var _Wagmi: ImageVector? = null
