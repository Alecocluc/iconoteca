package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeOrganic28: ImageVector
    get() {
        if (_ShapeOrganic28 != null) {
            return _ShapeOrganic28!!
        }
        _ShapeOrganic28 = ImageVector.Builder(
            name = "ShapeOrganic28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.88f, 11.06f)
                curveToRelative(0.45f, 0.15f, 1.06f, 0.4f, 1.67f, 0.85f)
                curveToRelative(1.25f, 0.9f, 2.45f, 2.5f, 2.45f, 5.26f)
                curveToRelative(0f, 3f, -1.38f, 5.24f, -3.56f, 6.7f)
                curveToRelative(-2.16f, 1.46f, -5.07f, 2.13f, -8.19f, 2.13f)
                curveToRelative(-3.39f, 0f, -6.48f, -0.61f, -8.72f, -2.48f)
                curveToRelative(-2.85f, -2.38f, -3.57f, -6.44f, -3.53f, -9.97f)
                arcTo(15.6f, 15.6f, 0f, false, true, 3.05f, 8.1f)
                arcToRelative(9.75f, 9.75f, 0f, false, true, 3.1f, -4.2f)
                arcToRelative(10.44f, 10.44f, 0f, false, true, 9.48f, -1.31f)
                curveToRelative(0.79f, 0.3f, 1.63f, 0.77f, 2.27f, 1.51f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 1.08f, 3.03f)
                curveToRelative(0f, 2.04f, 0.63f, 2.91f, 1.1f, 3.3f)
                curveToRelative(0.5f, 0.41f, 1.2f, 0.42f, 1.8f, 0.62f)
                close()
            }
        }.build()
        return _ShapeOrganic28!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic28: ImageVector? = null
