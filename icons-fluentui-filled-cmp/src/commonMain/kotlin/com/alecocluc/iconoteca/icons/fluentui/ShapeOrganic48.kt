package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeOrganic48: ImageVector
    get() {
        if (_ShapeOrganic48 != null) {
            return _ShapeOrganic48!!
        }
        _ShapeOrganic48 = ImageVector.Builder(
            name = "ShapeOrganic48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.65f, 20.43f)
                arcToRelative(11.3f, 11.3f, 0f, false, false, -2.95f, -1.4f)
                curveToRelative(-1.05f, -0.32f, -2.15f, -0.28f, -3.04f, -1.01f)
                curveToRelative(-0.78f, -0.65f, -1.82f, -2.1f, -1.82f, -5.47f)
                arcToRelative(7.6f, 7.6f, 0f, false, false, -1.72f, -5.02f)
                arcTo(9.06f, 9.06f, 0f, false, false, 26.47f, 5f)
                arcToRelative(14.65f, 14.65f, 0f, false, false, -5.04f, -1f)
                curveToRelative(-3.52f, 0f, -7.34f, 0.8f, -10.53f, 3.18f)
                arcToRelative(16.2f, 16.2f, 0f, false, false, -5.16f, 6.98f)
                curveToRelative(-1f, 2.49f, -1.44f, 4.95f, -1.61f, 6.79f)
                curveToRelative(-0.67f, 6.73f, 0.74f, 14.52f, 6.35f, 18.89f)
                curveToRelative(4f, 3.1f, 9.4f, 4.16f, 15.04f, 4.16f)
                curveToRelative(5.18f, 0f, 9.79f, -1.16f, 13.12f, -3.63f)
                curveTo(42.04f, 37.87f, 44f, 34.1f, 44f, 29.2f)
                curveToRelative(0f, -4.6f, -2.15f, -7.28f, -4.35f, -8.76f)
                close()
            }
        }.build()
        return _ShapeOrganic48!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic48: ImageVector? = null
