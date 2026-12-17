package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Klook: ImageVector
    get() {
        if (_Klook != null) {
            return _Klook!!
        }
        _Klook = ImageVector.Builder(
            name = "Klook",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.8f, 0f)
                arcTo(4.79f, 4.79f, 0f, false, false, 0f, 4.8f)
                verticalLineToRelative(14.4f)
                curveTo(0f, 21.86f, 2.14f, 24f, 4.8f, 24f)
                horizontalLineToRelative(14.4f)
                curveToRelative(2.66f, 0f, 4.8f, -2.14f, 4.8f, -4.8f)
                verticalLineTo(4.8f)
                curveTo(24f, 2.14f, 21.86f, 0f, 19.2f, 0f)
                horizontalLineTo(4.8f)
                close()
                moveTo(12f, 3.449f)
                verticalLineToRelative(0.001f)
                curveToRelative(4.242f, 0f, 7.833f, 1.904f, 7.833f, 6.17f)
                curveToRelative(0f, 2.932f, -3.86f, 7.815f, -6.164f, 10.164f)
                curveToRelative(-0.99f, 1.008f, -2.32f, 1.036f, -3.338f, 0f)
                curveToRelative(-2.303f, -2.349f, -6.164f, -7.232f, -6.164f, -10.164f)
                curveToRelative(0f, -4.162f, 3.476f, -6.171f, 7.833f, -6.171f)
                close()
                moveToRelative(3.54f, 2.155f)
                lineToRelative(-5.05f, 4.96f)
                lineToRelative(5.05f, 4.956f)
                arcToRelative(1.84f, 1.84f, 0f, false, false, 0f, -2.634f)
                verticalLineToRelative(-0.001f)
                lineToRelative(-2.366f, -2.323f)
                lineToRelative(2.366f, -2.323f)
                arcToRelative(1.84f, 1.84f, 0f, false, false, 0f, -2.635f)
                close()
                moveToRelative(-7.349f, 0.144f)
                verticalLineToRelative(9.772f)
                arcToRelative(1.86f, 1.86f, 0f, false, false, 1.868f, -1.852f)
                verticalLineTo(7.602f)
                arcToRelative(1.86f, 1.86f, 0f, false, false, -1.866f, -1.854f)
                horizontalLineToRelative(-0.002f)
                close()
            }
        }.build()
        return _Klook!!
    }

@Suppress("ObjectPropertyName")
private var _Klook: ImageVector? = null
