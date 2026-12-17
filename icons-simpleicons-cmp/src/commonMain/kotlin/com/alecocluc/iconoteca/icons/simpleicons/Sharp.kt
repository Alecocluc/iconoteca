package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sharp: ImageVector
    get() {
        if (_Sharp != null) {
            return _Sharp!!
        }
        _Sharp = ImageVector.Builder(
            name = "Sharp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.2209f, 0.0875f)
                verticalLineToRelative(5.9613f)
                lineToRelative(-3.7433f, 0.5012f)
                verticalLineToRelative(3.5233f)
                lineToRelative(3.7433f, -0.5012f)
                verticalLineToRelative(3.5735f)
                lineToRelative(3.492f, -0.4672f)
                verticalLineTo(9.1047f)
                lineTo(24f, 8.2634f)
                lineToRelative(-0.4631f, -3.4613f)
                lineToRelative(-5.824f, 0.7794f)
                verticalLineTo(0.0875f)
                close()
                moveTo(6.287f, 1.145f)
                verticalLineToRelative(5.9618f)
                lineTo(0f, 7.9483f)
                lineToRelative(0.4634f, 3.4613f)
                lineToRelative(5.8514f, -0.7834f)
                lineToRelative(3.4644f, -0.4637f)
                verticalLineTo(1.145f)
                close()
                moveToRelative(3.5198f, 9.7185f)
                lineToRelative(-3.492f, 0.4675f)
                verticalLineToRelative(3.578f)
                lineToRelative(-6.183f, 0.8276f)
                lineToRelative(0.4633f, 3.4613f)
                lineToRelative(5.8239f, -0.7796f)
                verticalLineToRelative(5.4942f)
                horizontalLineToRelative(3.492f)
                verticalLineToRelative(-5.962f)
                lineToRelative(3.6114f, -0.4834f)
                verticalLineTo(13.944f)
                lineToRelative(-3.7156f, 0.4973f)
                close()
                moveToRelative(13.73f, 1.7405f)
                lineToRelative(-5.824f, 0.779f)
                lineToRelative(-3.492f, 0.4673f)
                verticalLineToRelative(9.0179f)
                horizontalLineToRelative(3.492f)
                verticalLineToRelative(-5.9618f)
                lineTo(24f, 16.0652f)
                close()
            }
        }.build()
        return _Sharp!!
    }

@Suppress("ObjectPropertyName")
private var _Sharp: ImageVector? = null
