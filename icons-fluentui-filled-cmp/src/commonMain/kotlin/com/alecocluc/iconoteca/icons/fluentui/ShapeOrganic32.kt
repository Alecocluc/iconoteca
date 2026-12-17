package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeOrganic32: ImageVector
    get() {
        if (_ShapeOrganic32 != null) {
            return _ShapeOrganic32!!
        }
        _ShapeOrganic32 = ImageVector.Builder(
            name = "ShapeOrganic32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.26f, 11.78f)
                curveToRelative(-0.5f, -0.41f, -1.22f, -1.38f, -1.22f, -3.7f)
                curveToRelative(0f, -1.52f, -0.51f, -2.7f, -1.31f, -3.6f)
                arcTo(6.8f, 6.8f, 0f, false, false, 18f, 2.7f)
                arcToRelative(11.45f, 11.45f, 0f, false, false, -3.74f, -0.7f)
                curveToRelative(-3.18f, 0f, -5.6f, 0.87f, -7.41f, 2.24f)
                arcToRelative(11.4f, 11.4f, 0f, false, false, -3.63f, 4.91f)
                curveToRelative(-0.7f, 1.75f, -1f, 3.48f, -1.13f, 4.76f)
                curveToRelative(-0.45f, 4.6f, 0.3f, 10.08f, 4.04f, 13.2f)
                curveTo(8.75f, 29.28f, 12.36f, 30f, 16.29f, 30f)
                curveToRelative(3.62f, 0f, 7.01f, -0.78f, 9.53f, -2.48f)
                arcTo(9.1f, 9.1f, 0f, false, false, 30f, 19.66f)
                curveToRelative(0f, -3.2f, -1.36f, -5.1f, -2.8f, -6.18f)
                curveToRelative(-0.7f, -0.52f, -1.4f, -0.83f, -1.91f, -1f)
                curveToRelative(-0.67f, -0.23f, -1.47f, -0.23f, -2.03f, -0.7f)
                close()
            }
        }.build()
        return _ShapeOrganic32!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic32: ImageVector? = null
