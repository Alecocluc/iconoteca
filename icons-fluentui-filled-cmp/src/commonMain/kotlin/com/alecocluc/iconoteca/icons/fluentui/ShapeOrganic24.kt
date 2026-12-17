package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeOrganic24: ImageVector
    get() {
        if (_ShapeOrganic24 != null) {
            return _ShapeOrganic24!!
        }
        _ShapeOrganic24 = ImageVector.Builder(
            name = "ShapeOrganic24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.85f, 8.95f)
                curveToRelative(-0.35f, -0.3f, -0.85f, -0.97f, -0.85f, -2.6f)
                curveToRelative(0f, -1.07f, -0.34f, -1.92f, -0.88f, -2.56f)
                arcToRelative(4.6f, 4.6f, 0f, false, false, -1.85f, -1.29f)
                arcToRelative(7.36f, 7.36f, 0f, false, false, -2.53f, -0.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -5.28f, 1.6f)
                arcToRelative(8.12f, 8.12f, 0f, false, false, -2.6f, 3.5f)
                arcToRelative(12.4f, 12.4f, 0f, false, false, -0.8f, 3.38f)
                curveToRelative(-0.33f, 3.35f, 0.4f, 7.27f, 3.2f, 9.44f)
                curveToRelative(2f, 1.56f, 4.7f, 2.08f, 7.5f, 2.08f)
                curveToRelative(2.57f, 0f, 4.87f, -0.57f, 6.54f, -1.82f)
                arcToRelative(6.68f, 6.68f, 0f, false, false, 2.7f, -5.62f)
                arcToRelative(5.05f, 5.05f, 0f, false, false, -3.7f, -5.14f)
                curveToRelative(-0.47f, -0.15f, -1.05f, -0.14f, -1.45f, -0.47f)
                close()
            }
        }.build()
        return _ShapeOrganic24!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeOrganic24: ImageVector? = null
