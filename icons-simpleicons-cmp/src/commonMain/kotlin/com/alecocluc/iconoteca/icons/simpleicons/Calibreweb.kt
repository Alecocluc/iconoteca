package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Calibreweb: ImageVector
    get() {
        if (_Calibreweb != null) {
            return _Calibreweb!!
        }
        _Calibreweb = ImageVector.Builder(
            name = "Calibreweb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.736f, 0.083f)
                quadToRelative(4.9353f, -0.6785f, 5.5252f, 4.1915f)
                quadToRelative(-1.104f, 5.4862f, -6.4778f, 7.1446f)
                quadToRelative(-1.3131f, 0.3981f, -2.6673f, 0.1905f)
                quadToRelative(-0.409f, -0.133f, -0.6668f, -0.4763f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, 0f, -1.7147f)
                quadToRelative(4.0727f, 0.4425f, 6.4778f, -3.0484f)
                quadToRelative(0.8668f, -1.3161f, 0.5715f, -2.8578f)
                quadToRelative(-0.5576f, -1.2044f, -1.9052f, -1.1432f)
                quadToRelative(-2.7075f, 0.4504f, -4.382f, 2.6674f)
                quadToRelative(-3.9135f, 5.7548f, -2.4768f, 12.5745f)
                quadToRelative(1.59f, 5.4391f, 6.954f, 3.5246f)
                quadToRelative(1.458f, -0.7474f, 2.6674f, -1.81f)
                quadToRelative(1.627f, 0.6834f, 0.8573f, 2.2864f)
                quadToRelative(-4.452f, 3.9011f, -9.8119f, 1.4289f)
                quadToRelative(-3.1384f, -2.512f, -3.5247f, -6.573f)
                quadToRelative(-0.858f, -7.33f, 3.62f, -13.1462f)
                quadTo(10.673f, 0.9268f, 13.736f, 0.083f)
            }
        }.build()
        return _Calibreweb!!
    }

@Suppress("ObjectPropertyName")
private var _Calibreweb: ImageVector? = null
