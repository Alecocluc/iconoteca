package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BeachAccess: ImageVector
    get() {
        if (_BeachAccess != null) {
            return _BeachAccess!!
        }
        _BeachAccess = ImageVector.Builder(
            name = "BeachAccess",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.13f, 14.56f)
                lineToRelative(1.43f, -1.43f)
                lineToRelative(5.73f, 5.73f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.03f, 0f, 1.43f)
                curveToRelative(-0.39f, 0.39f, -1.03f, 0.39f, -1.43f, 0f)
                lineToRelative(-5.73f, -5.73f)
                close()
                moveToRelative(4.29f, -5.73f)
                lineToRelative(1.27f, -1.27f)
                curveToRelative(0.89f, -0.89f, 0.77f, -2.43f, -0.31f, -3.08f)
                arcToRelative(10.1f, 10.1f, 0f, false, false, -12.4f, 1.47f)
                curveToRelative(3.93f, -1.3f, 8.31f, -0.25f, 11.44f, 2.88f)
                close()
                moveTo(5.95f, 5.98f)
                curveToRelative(-3.36f, 3.37f, -3.85f, 8.51f, -1.48f, 12.4f)
                curveToRelative(0.66f, 1.08f, 2.19f, 1.21f, 3.08f, 0.31f)
                lineToRelative(1.27f, -1.27f)
                curveTo(5.7f, 14.29f, 4.65f, 9.91f, 5.95f, 5.98f)
                close()
                moveToRelative(0.02f, -0.02f)
                lineToRelative(-0.01f, 0.01f)
                curveToRelative(-0.38f, 3.01f, 1.17f, 6.88f, 4.3f, 10.02f)
                lineToRelative(5.73f, -5.73f)
                curveToRelative(-3.13f, -3.13f, -7.01f, -4.68f, -10.02f, -4.3f)
                close()
            }
        }.build()
        return _BeachAccess!!
    }

@Suppress("ObjectPropertyName")
private var _BeachAccess: ImageVector? = null
