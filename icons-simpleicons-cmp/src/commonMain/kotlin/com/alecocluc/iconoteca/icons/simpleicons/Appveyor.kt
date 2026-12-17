package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Appveyor: ImageVector
    get() {
        if (_Appveyor != null) {
            return _Appveyor!!
        }
        _Appveyor = ImageVector.Builder(
            name = "Appveyor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(18.6f, 0f, 24f, 5.4f, 24f, 12f)
                curveTo(24f, 18.6f, 18.6f, 24f, 12f, 24f)
                curveTo(5.4f, 24f, 0f, 18.6f, 0f, 12f)
                curveTo(0f, 5.4f, 5.4f, 0f, 12f, 0f)
                close()
                moveToRelative(2.94f, 14.34f)
                curveTo(16.26f, 12.66f, 16.08f, 10.26f, 14.4f, 9f)
                curveTo(12.78f, 7.74f, 10.38f, 8.04f, 9f, 9.72f)
                curveTo(7.68f, 11.4f, 7.86f, 13.8f, 9.54f, 15.06f)
                curveToRelative(1.68f, 1.26f, 4.08f, 0.96f, 5.4f, -0.72f)
                close()
                moveToRelative(-6.42f, 7.8f)
                curveToRelative(0.72f, 0.3f, 2.28f, 0.6f, 3.06f, 0.6f)
                lineToRelative(5.22f, -7.56f)
                curveToRelative(1.68f, -2.52f, 1.26f, -5.94f, -1.08f, -7.8f)
                curveToRelative(-2.1f, -1.68f, -5.04f, -1.62f, -7.14f, 0f)
                lineToRelative(-7.26f, 5.58f)
                curveToRelative(0.18f, 1.92f, 0.72f, 2.88f, 0.72f, 2.94f)
                lineToRelative(4.14f, -4.5f)
                curveToRelative(-0.3f, 1.98f, 0.42f, 4.02f, 2.1f, 5.28f)
                curveToRelative(1.44f, 1.14f, 3.18f, 1.44f, 4.86f, 1.08f)
                close()
            }
        }.build()
        return _Appveyor!!
    }

@Suppress("ObjectPropertyName")
private var _Appveyor: ImageVector? = null
