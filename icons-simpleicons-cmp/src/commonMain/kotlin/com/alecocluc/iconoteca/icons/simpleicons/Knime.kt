package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Knime: ImageVector
    get() {
        if (_Knime != null) {
            return _Knime!!
        }
        _Knime = ImageVector.Builder(
            name = "Knime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.445f, 21.393f)
                lineToRelative(11.54f, -0.775f)
                lineToRelative(0.451f, 0.775f)
                close()
                moveTo(7.56f, 11.113f)
                lineToRelative(-5.092f, 10.28f)
                horizontalLineToRelative(-0.904f)
                close()
                moveToRelative(10.427f, 2.652f)
                lineToRelative(-6.43f, -9.505f)
                lineToRelative(0.452f, -0.775f)
                close()
                moveToRelative(2.57f, 5.216f)
                lineToRelative(0.627f, 0.896f)
                lineToRelative(-10.652f, 0.707f)
                close()
                moveTo(4.655f, 20.976f)
                lineToRelative(-1.143f, 0.09f)
                lineToRelative(4.709f, -9.488f)
                close()
                moveToRelative(6.173f, -14.667f)
                lineToRelative(0.476f, -0.998f)
                lineToRelative(5.984f, 8.782f)
                close()
                moveToRelative(8.272f, 11.055f)
                lineToRelative(0.847f, 1.015f)
                lineToRelative(-8.685f, 1.413f)
                close()
                moveTo(6.76f, 20.532f)
                lineToRelative(-1.32f, 0.224f)
                lineToRelative(3.11f, -8.162f)
                close()
                moveToRelative(3.406f, -12.189f)
                lineToRelative(0.472f, -1.207f)
                lineToRelative(5.558f, 6.732f)
                close()
                moveToRelative(7.403f, 7.54f)
                lineToRelative(1.13f, 1.016f)
                lineToRelative(-6.378f, 1.98f)
                close()
                moveToRelative(-8.759f, 4.08f)
                lineToRelative(-1.46f, 0.448f)
                lineToRelative(1.46f, -6.44f)
                close()
                moveToRelative(0.8f, -9.539f)
                lineToRelative(0.363f, -1.48f)
                lineToRelative(4.868f, 4.477f)
                close()
                moveToRelative(-0.348f, 9.402f)
                verticalLineToRelative(-7.851f)
                lineToRelative(0.244f, -1.085f)
                lineToRelative(6.864f, 3.926f)
                lineToRelative(0.834f, 0.758f)
                lineTo(10.34f, 19.5f)
                close()
                moveTo(12.01f, 1.694f)
                lineTo(0f, 22.306f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _Knime!!
    }

@Suppress("ObjectPropertyName")
private var _Knime: ImageVector? = null
