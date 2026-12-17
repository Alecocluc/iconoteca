package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Statista: ImageVector
    get() {
        if (_Statista != null) {
            return _Statista!!
        }
        _Statista = ImageVector.Builder(
            name = "Statista",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.8597f, 0f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.8404f, 0.8404f)
                verticalLineToRelative(15.2165f)
                horizontalLineTo(0.14f)
                reflectiveCurveToRelative(3.6114f, -0.0681f, 5.1428f, -0.8739f)
                arcToRelative(10.89f, 10.89f, 0f, false, false, 3.337f, -3.0513f)
                lineToRelative(0.903f, -1.2746f)
                lineToRelative(0.2857f, -0.4062f)
                curveToRelative(0.0343f, -0.04f, 0.1821f, -0.2571f, 0.2678f, -0.3828f)
                reflectiveCurveToRelative(0.4581f, -0.6506f, 0.8181f, -1.1764f)
                arcToRelative(16.94f, 16.94f, 0f, false, true, 5.2623f, -4.7433f)
                curveToRelative(3.3371f, -1.7142f, 7.76f, -1.5424f, 7.76f, -1.5424f)
                horizontalLineToRelative(0.0681f)
                verticalLineTo(0.8917f)
                arcTo(0.84f, 0.84f, 0f, false, false, 23.1455f, 0f)
                close()
                moveToRelative(23.1195f, 7.9487f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -0.2166f, 0.029f)
                reflectiveCurveToRelative(-3.6054f, 0.068f, -5.154f, 0.8794f)
                arcToRelative(10.86f, 10.86f, 0f, false, false, -3.3382f, 3.0458f)
                lineToRelative(-0.885f, 1.2801f)
                curveToRelative(-0.1314f, 0.1829f, -0.257f, 0.3652f, -0.2913f, 0.4052f)
                lineToRelative(-0.269f, 0.3828f)
                lineToRelative(-0.817f, 1.1774f)
                reflectiveCurveToRelative(-2.1776f, 3.1433f, -5.2633f, 4.7433f)
                curveToRelative(-3.2f, 1.6629f, -7.3882f, 1.5539f, -7.731f, 1.5425f)
                verticalLineToRelative(1.7142f)
                arcTo(0.84f, 0.84f, 0f, false, false, 0.8541f, 24f)
                horizontalLineToRelative(22.2857f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, 0.8393f, -0.8404f)
                close()
            }
        }.build()
        return _Statista!!
    }

@Suppress("ObjectPropertyName")
private var _Statista: ImageVector? = null
