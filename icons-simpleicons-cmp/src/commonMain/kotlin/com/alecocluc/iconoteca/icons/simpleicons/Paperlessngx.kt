package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Paperlessngx: ImageVector
    get() {
        if (_Paperlessngx != null) {
            return _Paperlessngx!!
        }
        _Paperlessngx = ImageVector.Builder(
            name = "Paperlessngx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.338f, 23.028f)
                curveToRelative(-0.117f, -0.56f, -0.353f, -1.678f, -0.382f, -1.678f)
                curveToRelative(-4.977f, -2.975f, -4.388f, -8.128f, -2.739f, -11.073f)
                curveToRelative(0.353f, 3.71f, 6.92f, 6.273f, 3.092f, 10.808f)
                curveToRelative(-0.03f, 0.059f, 0.177f, 0.765f, 0.353f, 1.413f)
                curveToRelative(0.766f, -1.296f, 1.915f, -2.856f, 1.856f, -3.004f)
                curveTo(3.806f, 8.01f, 18.53f, 7.126f, 21.592f, 0f)
                curveToRelative(1.385f, 6.89f, -0.706f, 17.55f, -12.544f, 20.26f)
                curveToRelative(-0.06f, 0.03f, -2.15f, 3.71f, -2.238f, 3.74f)
                curveToRelative(0f, -0.059f, -0.884f, -0.03f, -0.766f, -0.324f)
                curveToRelative(0.059f, -0.177f, 0.177f, -0.412f, 0.294f, -0.648f)
                close()
                moveToRelative(-0.147f, -2.768f)
                curveToRelative(1.502f, -1.737f, -0.265f, -4.712f, -1.325f, -5.683f)
                curveToRelative(1.796f, 3.092f, 1.679f, 4.888f, 1.325f, 5.683f)
                close()
            }
        }.build()
        return _Paperlessngx!!
    }

@Suppress("ObjectPropertyName")
private var _Paperlessngx: ImageVector? = null
