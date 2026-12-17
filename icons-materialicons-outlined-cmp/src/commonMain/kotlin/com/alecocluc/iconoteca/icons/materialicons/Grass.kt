package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Grass: ImageVector
    get() {
        if (_Grass != null) {
            return _Grass!!
        }
        _Grass = ImageVector.Builder(
            name = "Grass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 20f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5.75f)
                arcTo(8.032f, 8.032f, 0f, false, false, 2f, 12.26f)
                curveToRelative(0.64f, -0.16f, 1.31f, -0.26f, 2f, -0.26f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                close()
                moveToRelative(10f, -7.74f)
                curveToRelative(-0.64f, -0.16f, -1.31f, -0.26f, -2f, -0.26f)
                curveToRelative(-2.93f, 0f, -5.48f, 1.58f, -6.88f, 3.93f)
                arcToRelative(9.82f, 9.82f, 0f, false, true, 0.87f, 4.07f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5.75f)
                arcTo(8.061f, 8.061f, 0f, false, true, 22f, 12.26f)
                close()
                moveToRelative(-6.36f, -1.24f)
                arcToRelative(10.03f, 10.03f, 0f, false, true, 4.09f, -5f)
                curveTo(15.44f, 6.16f, 12f, 9.67f, 12f, 14f)
                verticalLineToRelative(0.02f)
                curveToRelative(0.95f, -1.27f, 2.2f, -2.3f, 3.64f, -3f)
                close()
                moveToRelative(-4.22f, -2.17f)
                arcTo(8.527f, 8.527f, 0f, false, false, 6.7f, 4f)
                curveTo(8.14f, 5.86f, 9f, 8.18f, 9f, 10.71f)
                curveToRelative(0f, 0.21f, -0.03f, 0.41f, -0.04f, 0.61f)
                curveToRelative(0.43f, 0.24f, 0.83f, 0.52f, 1.22f, 0.82f)
                arcToRelative(9.91f, 9.91f, 0f, false, true, 1.24f, -3.29f)
                close()
            }
        }.build()
        return _Grass!!
    }

@Suppress("ObjectPropertyName")
private var _Grass: ImageVector? = null
