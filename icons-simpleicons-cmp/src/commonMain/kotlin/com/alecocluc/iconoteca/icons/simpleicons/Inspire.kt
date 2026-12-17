package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Inspire: ImageVector
    get() {
        if (_Inspire != null) {
            return _Inspire!!
        }
        _Inspire = ImageVector.Builder(
            name = "Inspire",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(3.873f, 3.6875f)
                curveToRelative(1.0359f, -0.0008f, 1.8758f, 0.8391f, 1.875f, 1.875f)
                curveToRelative(-0.0003f, 1.035f, -0.8399f, 1.8738f, -1.875f, 1.873f)
                curveTo(2.8387f, 7.4352f, 2.0003f, 6.5968f, 2f, 5.5625f)
                curveToRelative(-0.0008f, -1.035f, 0.838f, -1.8747f, 1.873f, -1.875f)
                close()
                moveToRelative(4.4903f, 0.5078f)
                horizontalLineToRelative(3.5312f)
                lineToRelative(6.7344f, 10.8125f)
                horizontalLineToRelative(0.045f)
                verticalLineTo(4.1953f)
                horizontalLineTo(22f)
                verticalLineToRelative(16.1172f)
                horizontalLineToRelative(-3.5469f)
                lineToRelative(-6.7168f, -10.791f)
                horizontalLineToRelative(-0.0468f)
                verticalLineToRelative(10.791f)
                horizontalLineTo(8.3633f)
                verticalLineTo(4.1953f)
                close()
                moveToRelative(-6.123f, 4.7871f)
                reflectiveCurveToRelative(0.013f, 0.0041f, 3.3886f, 0f)
                verticalLineToRelative(11.2754f)
                horizontalLineTo(2.2402f)
                verticalLineTo(8.9824f)
                close()
            }
        }.build()
        return _Inspire!!
    }

@Suppress("ObjectPropertyName")
private var _Inspire: ImageVector? = null
