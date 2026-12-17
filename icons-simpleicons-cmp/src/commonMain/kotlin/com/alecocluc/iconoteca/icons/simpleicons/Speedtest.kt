package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Speedtest: ImageVector
    get() {
        if (_Speedtest != null) {
            return _Speedtest!!
        }
        _Speedtest = ImageVector.Builder(
            name = "Speedtest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.628f, 16.186f)
                lineToRelative(-2.047f, -2.14f)
                lineToRelative(6.791f, -5.953f)
                lineToRelative(1.21f, 1.302f)
                close()
                moveToRelative(8.837f, 6.047f)
                curveToRelative(2.14f, -2.14f, 3.535f, -5.117f, 3.535f, -8.466f)
                curveToRelative(0f, -6.604f, -5.395f, -12f, -12f, -12f)
                reflectiveCurveToRelative(-12f, 5.396f, -12f, 12f)
                curveToRelative(0f, 3.35f, 1.302f, 6.326f, 3.535f, 8.466f)
                lineToRelative(1.674f, -1.675f)
                curveToRelative(-1.767f, -1.767f, -2.79f, -4.093f, -2.79f, -6.79f)
                arcTo(9.568f, 9.568f, 0f, false, true, 12f, 4.185f)
                arcToRelative(9.568f, 9.568f, 0f, false, true, 9.581f, 9.581f)
                curveToRelative(0f, 2.605f, -1.116f, 5.024f, -2.79f, 6.791f)
                close()
            }
        }.build()
        return _Speedtest!!
    }

@Suppress("ObjectPropertyName")
private var _Speedtest: ImageVector? = null
