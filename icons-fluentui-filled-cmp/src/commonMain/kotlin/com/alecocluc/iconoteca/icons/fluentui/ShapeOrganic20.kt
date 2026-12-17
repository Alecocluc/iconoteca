package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeOrganic20: ImageVector
    get() {
        if (_ShapeOrganic20 != null) {
            return _ShapeOrganic20!!
        }
        _ShapeOrganic20 = ImageVector.Builder(
            name = "ShapeOrganic20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 7.83f)
                curveToRelative(0.42f, 0.32f, 0.89f, 0.33f, 1.35f, 0.53f)
                curveToRelative(0.25f, 0.1f, 0.57f, 0.3f, 0.9f, 0.6f)
                curveToRelative(0.66f, 0.63f, 1.25f, 1.72f, 1.25f, 3.54f)
                arcToRelative(4.73f, 4.73f, 0f, false, true, -2.54f, 4.33f)
                curveTo(13.97f, 17.68f, 12f, 18f, 10f, 18f)
                curveToRelative(-2.19f, 0f, -4.21f, -0.38f, -5.68f, -1.62f)
                curveToRelative(-1.91f, -1.6f, -2.35f, -4.35f, -2.32f, -6.7f)
                curveToRelative(0f, -0.66f, 0.09f, -2.12f, 0.67f, -3.61f)
                curveToRelative(0.4f, -1f, 1.02f, -2.02f, 2.01f, -2.8f)
                arcTo(6.65f, 6.65f, 0f, false, true, 8.86f, 2f)
                curveToRelative(0.25f, 0f, 1.23f, 0.05f, 2.26f, 0.4f)
                curveToRelative(1.15f, 0.4f, 2.48f, 1.28f, 2.48f, 3.1f)
                curveToRelative(0f, 1.36f, 0.49f, 2f, 0.9f, 2.33f)
                close()
            }
        }.build()
        return _ShapeOrganic20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic20: ImageVector? = null
