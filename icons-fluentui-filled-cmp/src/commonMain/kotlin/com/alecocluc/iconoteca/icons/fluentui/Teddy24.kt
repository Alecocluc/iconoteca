package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Teddy24: ImageVector
    get() {
        if (_Teddy24 != null) {
            return _Teddy24!!
        }
        _Teddy24 = ImageVector.Builder(
            name = "Teddy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.2f, 10.27f)
                arcToRelative(4f, 4f, 0f, false, true, 6.25f, -4.96f)
                arcToRelative(9.24f, 9.24f, 0f, false, false, -6.24f, 4.96f)
                close()
                moveToRelative(11.34f, -4.96f)
                arcTo(3.99f, 3.99f, 0f, false, true, 21.5f, 8f)
                curveToRelative(0f, 0.84f, -0.26f, 1.63f, -0.7f, 2.27f)
                arcToRelative(9.24f, 9.24f, 0f, false, false, -6.26f, -4.96f)
                close()
                moveToRelative(-7.91f, 14f)
                arcTo(7.19f, 7.19f, 0f, false, true, 3.5f, 13.5f)
                curveTo(3.5f, 9.36f, 7.3f, 6f, 12f, 6f)
                reflectiveCurveToRelative(8.5f, 3.36f, 8.5f, 7.5f)
                arcToRelative(7.19f, 7.19f, 0f, false, true, -3.13f, 5.81f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -10.74f, 0f)
                close()
                moveTo(15f, 17.14f)
                curveToRelative(-0.45f, -0.4f, -0.98f, -0.7f, -1.54f, -0.9f)
                curveToRelative(-0.17f, 0.44f, -0.76f, 0.76f, -1.46f, 0.76f)
                reflectiveCurveToRelative(-1.3f, -0.32f, -1.46f, -0.76f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3f, 3.65f)
                curveToRelative(1.3f, 0.7f, 2.82f, 1.11f, 4.46f, 1.11f)
                curveToRelative(1.64f, 0f, 3.16f, -0.4f, 4.46f, -1.11f)
                arcTo(4.48f, 4.48f, 0f, false, false, 15f, 17.14f)
                close()
            }
        }.build()
        return _Teddy24!!
    }

@Suppress("ObjectPropertyName")
private var _Teddy24: ImageVector? = null
