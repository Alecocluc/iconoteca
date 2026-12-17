package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Solidity: ImageVector
    get() {
        if (_Solidity != null) {
            return _Solidity!!
        }
        _Solidity = ImageVector.Builder(
            name = "Solidity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.409f, 6.608f)
                lineTo(7.981f, 0.255f)
                lineToRelative(3.572f, 6.353f)
                horizontalLineTo(4.409f)
                close()
                moveTo(8.411f, 0f)
                lineToRelative(3.569f, 6.348f)
                lineTo(15.552f, 0f)
                horizontalLineTo(8.411f)
                close()
                moveToRelative(4.036f, 17.392f)
                lineToRelative(3.572f, 6.354f)
                lineToRelative(3.575f, -6.354f)
                horizontalLineToRelative(-7.147f)
                close()
                moveToRelative(-0.608f, -10.284f)
                horizontalLineToRelative(-7.43f)
                lineToRelative(3.715f, 6.605f)
                lineToRelative(3.715f, -6.605f)
                close()
                moveToRelative(0.428f, -0.25f)
                horizontalLineToRelative(7.428f)
                lineTo(15.982f, 0.255f)
                lineToRelative(-3.715f, 6.603f)
                close()
                moveTo(15.589f, 24f)
                lineToRelative(-3.569f, -6.349f)
                lineTo(8.448f, 24f)
                horizontalLineToRelative(7.141f)
                close()
                moveToRelative(-3.856f, -6.858f)
                horizontalLineTo(4.306f)
                lineToRelative(3.712f, 6.603f)
                lineToRelative(3.715f, -6.603f)
                close()
                moveToRelative(0.428f, -0.25f)
                horizontalLineToRelative(7.433f)
                lineToRelative(-3.718f, -6.605f)
                lineToRelative(-3.715f, 6.605f)
                close()
            }
        }.build()
        return _Solidity!!
    }

@Suppress("ObjectPropertyName")
private var _Solidity: ImageVector? = null
