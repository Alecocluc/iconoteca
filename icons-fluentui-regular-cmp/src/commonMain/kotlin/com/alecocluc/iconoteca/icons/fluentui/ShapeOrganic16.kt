package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeOrganic16: ImageVector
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
                moveTo(13.1f, 6.52f)
                curveToRelative(-0.22f, -0.1f, -0.43f, -0.12f, -0.65f, -0.2f)
                arcToRelative(1.64f, 1.64f, 0f, false, true, -0.5f, -0.25f)
                curveToRelative(-0.35f, -0.27f, -0.76f, -0.81f, -0.76f, -1.97f)
                curveToRelative(0f, -1.62f, -1.19f, -2.4f, -2.2f, -2.75f)
                arcTo(6.49f, 6.49f, 0f, false, false, 6.96f, 1f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, -3.6f, 1.12f)
                arcToRelative(5.68f, 5.68f, 0f, false, false, -1.77f, 2.45f)
                arcToRelative(8.87f, 8.87f, 0f, false, false, -0.55f, 2.37f)
                curveTo(0.82f, 9.3f, 1.3f, 12.08f, 3.3f, 13.6f)
                curveTo(4.72f, 14.67f, 6.6f, 15f, 8.5f, 15f)
                curveToRelative(1.73f, 0f, 3.35f, -0.28f, 4.54f, -1.03f)
                arcToRelative(4.21f, 4.21f, 0f, false, false, 1.96f, -3.8f)
                curveToRelative(0f, -1.6f, -0.52f, -2.56f, -1.1f, -3.12f)
                arcToRelative(2.79f, 2.79f, 0f, false, false, -0.8f, -0.53f)
                close()
                moveTo(3.9f, 12.8f)
                curveTo(2.39f, 11.64f, 1.99f, 9.54f, 2f, 7.73f)
                arcToRelative(8.28f, 8.28f, 0f, false, true, 0.52f, -2.8f)
                curveToRelative(0.3f, -0.75f, 0.75f, -1.48f, 1.45f, -2.02f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, 4.7f, -0.61f)
                curveToRelative(0.84f, 0.3f, 1.52f, 0.82f, 1.52f, 1.8f)
                curveToRelative(0f, 1.44f, 0.54f, 2.29f, 1.15f, 2.76f)
                curveToRelative(0.56f, 0.43f, 1.34f, 0.41f, 1.86f, 0.92f)
                curveToRelative(1.47f, 1.4f, 0.92f, 4.32f, -0.7f, 5.34f)
                curveToRelative(-0.95f, 0.6f, -2.34f, 0.88f, -4f, 0.88f)
                curveToRelative(-1.82f, 0f, -3.44f, -0.32f, -4.6f, -1.2f)
                close()
            }
        }.build()
        return _ShapeOrganic16!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic16: ImageVector? = null
