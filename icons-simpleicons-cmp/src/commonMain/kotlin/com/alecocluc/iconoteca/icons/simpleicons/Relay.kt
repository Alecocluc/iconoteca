package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Relay: ImageVector
    get() {
        if (_Relay != null) {
            return _Relay!!
        }
        _Relay = ImageVector.Builder(
            name = "Relay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.26428f, 4.93674f)
                curveTo(1.01354f, 4.93674f, 0f, 5.95018f, 0f, 7.20093f)
                curveToRelative(0f, 1.25074f, 1.01363f, 2.26428f, 2.26437f, 2.26428f)
                curveToRelative(1.05365f, 0f, 1.9393f, -0.71975f, 2.1919f, -1.69462f)
                horizontalLineToRelative(10.3387f)
                curveToRelative(0.98764f, 0f, 1.79128f, 0.80368f, 1.79128f, 1.79146f)
                curveToRelative(0f, 0.98779f, -0.80359f, 1.79156f, -1.79128f, 1.79156f)
                horizontalLineToRelative(-5.7309f)
                curveToRelative(-1.67246f, 0f, -3.03319f, 1.36067f, -3.03319f, 3.03318f)
                curveToRelative(0f, 1.67252f, 1.36063f, 3.03301f, 3.0332f, 3.03301f)
                horizontalLineToRelative(10.49429f)
                curveToRelative(0.26987f, 0.9487f, 1.14197f, 1.64346f, 2.17735f, 1.64346f)
                curveToRelative(1.25074f, 0f, 2.26428f, -1.01344f, 2.26428f, -2.26419f)
                curveToRelative(0f, -1.25074f, -1.01354f, -2.26428f, -2.26428f, -2.26428f)
                curveToRelative(-1.0353f, 0f, -1.9074f, 0.69469f, -2.17735f, 1.64328f)
                horizontalLineTo(9.06397f)
                curveToRelative(-0.98777f, 0f, -1.79145f, -0.80359f, -1.79145f, -1.79128f)
                curveToRelative(0f, -0.98797f, 0.80358f, -1.79164f, 1.79146f, -1.79164f)
                horizontalLineToRelative(5.7309f)
                curveToRelative(1.67251f, 0f, 3.033f, -1.36063f, 3.033f, -3.0331f)
                curveToRelative(0f, -1.67246f, -1.36044f, -3.03319f, -3.033f, -3.03319f)
                horizontalLineTo(4.42718f)
                curveToRelative(-0.2863f, -0.92243f, -1.1464f, -1.59212f, -2.1629f, -1.59212f)
                close()
            }
        }.build()
        return _Relay!!
    }

@Suppress("ObjectPropertyName")
private var _Relay: ImageVector? = null
