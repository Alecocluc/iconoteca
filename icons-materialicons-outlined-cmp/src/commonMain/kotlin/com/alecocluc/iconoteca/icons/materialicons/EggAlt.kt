package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EggAlt: ImageVector
    get() {
        if (_EggAlt != null) {
            return _EggAlt!!
        }
        _EggAlt = ImageVector.Builder(
            name = "EggAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 9f)
                curveToRelative(-2f, -2f, -3.01f, -7f, -9.03f, -7f)
                curveTo(4.95f, 2f, 1.94f, 6f, 2f, 11.52f)
                curveTo(2.06f, 17.04f, 6.96f, 19f, 9.97f, 19f)
                curveToRelative(2.01f, 0f, 2.01f, 3f, 6.02f, 3f)
                curveTo(19f, 22f, 22f, 19f, 22f, 15.02f)
                curveTo(22f, 12f, 21.01f, 11f, 19f, 9f)
                close()
                moveToRelative(-3.01f, 11f)
                curveToRelative(-1.49f, 0f, -1.96f, -0.5f, -2.68f, -1.26f)
                curveToRelative(-0.65f, -0.69f, -1.65f, -1.74f, -3.34f, -1.74f)
                curveToRelative(-1.64f, 0f, -5.92f, -0.99f, -5.97f, -5.5f)
                curveToRelative(-0.03f, -2.51f, 0.68f, -4.62f, 1.99f, -5.95f)
                curveTo(7.01f, 4.52f, 8.35f, 4f, 9.97f, 4f)
                curveToRelative(3.34f, 0f, 4.51f, 1.86f, 5.86f, 4.02f)
                curveToRelative(0.55f, 0.88f, 1.07f, 1.71f, 1.76f, 2.39f)
                curveToRelative(1.9f, 1.89f, 2.41f, 2.4f, 2.41f, 4.61f)
                curveToRelative(0f, 2.85f, -2.12f, 4.98f, -4.01f, 4.98f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 12f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                close()
            }
        }.build()
        return _EggAlt!!
    }

@Suppress("ObjectPropertyName")
private var _EggAlt: ImageVector? = null
