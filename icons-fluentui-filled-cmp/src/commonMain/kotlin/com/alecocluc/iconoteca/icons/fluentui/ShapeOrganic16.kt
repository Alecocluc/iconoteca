package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeOrganic16: ImageVector
    get() {
        if (_ShapeOrganic16 != null) {
            return _ShapeOrganic16!!
        }
        _ShapeOrganic16 = ImageVector.Builder(
            name = "ShapeOrganic16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.95f, 6.07f)
                curveToRelative(-0.35f, -0.27f, -0.76f, -0.81f, -0.76f, -1.97f)
                curveToRelative(0f, -1.62f, -1.2f, -2.4f, -2.2f, -2.75f)
                arcTo(6.6f, 6.6f, 0f, false, false, 6.96f, 1f)
                curveToRelative(-1.56f, 0f, -2.74f, 0.48f, -3.62f, 1.23f)
                arcToRelative(6.17f, 6.17f, 0f, false, false, -1.75f, 2.65f)
                arcTo(10.38f, 10.38f, 0f, false, false, 1f, 8.3f)
                curveToRelative(-0.02f, 2.14f, 0.66f, 4.5f, 2.62f, 5.64f)
                curveToRelative(1.55f, 0.9f, 3.55f, 1.06f, 5.42f, 1.06f)
                curveToRelative(1.73f, 0f, 3.23f, -0.28f, 4.3f, -1.05f)
                curveToRelative(1.1f, -0.8f, 1.66f, -2.05f, 1.66f, -3.78f)
                curveToRelative(0f, -1.6f, -0.52f, -2.56f, -1.1f, -3.12f)
                arcToRelative(2.79f, 2.79f, 0f, false, false, -0.8f, -0.53f)
                curveToRelative(-0.4f, -0.18f, -0.8f, -0.18f, -1.15f, -0.45f)
                close()
            }
        }.build()
        return _ShapeOrganic16!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic16: ImageVector? = null
