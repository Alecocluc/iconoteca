package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kong: ImageVector
    get() {
        if (_Kong != null) {
            return _Kong!!
        }
        _Kong = ImageVector.Builder(
            name = "Kong",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.88f, 18.96f)
                horizontalLineToRelative(4.405f)
                lineToRelative(2.286f, 2.876f)
                lineToRelative(-0.393f, 0.979f)
                horizontalLineToRelative(-5.69f)
                lineToRelative(0.139f, -0.979f)
                lineToRelative(-1.341f, -2.117f)
                lineToRelative(0.594f, -0.759f)
                close()
                moveToRelative(3.152f, -12.632f)
                lineToRelative(2.36f, -0.004f)
                lineTo(24f, 18.97f)
                lineToRelative(-0.824f, 3.845f)
                horizontalLineToRelative(-4.547f)
                lineToRelative(0.283f, -1.083f)
                lineTo(9f, 9.912f)
                lineToRelative(2.032f, -3.584f)
                close()
                moveToRelative(4.17f, -5.144f)
                lineToRelative(4.932f, 3.876f)
                lineToRelative(-0.632f, 0.651f)
                lineToRelative(0.855f, 1.191f)
                verticalLineToRelative(1.273f)
                lineToRelative(-2.458f, 2.004f)
                lineToRelative(-4.135f, -4.884f)
                horizontalLineToRelative(-2.407f)
                lineToRelative(0.969f, -1.777f)
                lineToRelative(2.876f, -2.334f)
                close()
                moveTo(4.852f, 13.597f)
                lineToRelative(3.44f, -2.989f)
                lineToRelative(4.565f, 5.494f)
                lineToRelative(-1.296f, 2.012f)
                horizontalLineToRelative(-4.21f)
                lineToRelative(-2.912f, 3.822f)
                lineToRelative(-0.665f, 0.879f)
                horizontalLineTo(0f)
                verticalLineToRelative(-4.689f)
                lineToRelative(3.517f, -4.529f)
                horizontalLineToRelative(1.335f)
                close()
            }
        }.build()
        return _Kong!!
    }

@Suppress("ObjectPropertyName")
private var _Kong: ImageVector? = null
