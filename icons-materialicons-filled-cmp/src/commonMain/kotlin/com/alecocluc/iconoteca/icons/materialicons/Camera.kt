package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.4f, 10.5f)
                lineToRelative(4.77f, -8.26f)
                arcToRelative(9.984f, 9.984f, 0f, false, false, -8.49f, 2.01f)
                lineToRelative(3.66f, 6.35f)
                lineToRelative(0.06f, -0.1f)
                close()
                moveTo(21.54f, 9f)
                curveToRelative(-0.92f, -2.92f, -3.15f, -5.26f, -6f, -6.34f)
                lineTo(11.88f, 9f)
                horizontalLineToRelative(9.66f)
                close()
                moveToRelative(0.26f, 1f)
                horizontalLineToRelative(-7.49f)
                lineToRelative(0.29f, 0.5f)
                lineToRelative(4.76f, 8.25f)
                arcTo(9.91f, 9.91f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -0.69f, -0.07f, -1.35f, -0.2f, -2f)
                close()
                moveTo(8.54f, 12f)
                lineToRelative(-3.9f, -6.75f)
                arcTo(9.958f, 9.958f, 0f, false, false, 2.2f, 14f)
                horizontalLineToRelative(7.49f)
                lineToRelative(-1.15f, -2f)
                close()
                moveToRelative(-6.08f, 3f)
                curveToRelative(0.92f, 2.92f, 3.15f, 5.26f, 6f, 6.34f)
                lineTo(12.12f, 15f)
                horizontalLineTo(2.46f)
                close()
                moveToRelative(11.27f, 0f)
                lineToRelative(-3.9f, 6.76f)
                arcToRelative(9.984f, 9.984f, 0f, false, false, 8.49f, -2.01f)
                lineToRelative(-3.66f, -6.35f)
                lineToRelative(-0.93f, 1.6f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null
