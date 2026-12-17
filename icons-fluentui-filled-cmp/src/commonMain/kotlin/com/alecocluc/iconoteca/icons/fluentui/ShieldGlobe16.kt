package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldGlobe16: ImageVector
    get() {
        if (_ShieldGlobe16 != null) {
            return _ShieldGlobe16!!
        }
        _ShieldGlobe16 = ImageVector.Builder(
            name = "ShieldGlobe16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.35f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                arcTo(5.72f, 5.72f, 0f, false, true, 3.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, 1.64f, 5.4f, 4.84f, 6.47f)
                curveToRelative(0.1f, 0.04f, 0.22f, 0.04f, 0.32f, 0f)
                curveTo(11.36f, 12.91f, 13f, 10.72f, 13f, 7.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                curveToRelative(-1.53f, 0f, -2.9f, -0.61f, -4.15f, -1.85f)
                close()
                moveTo(8f, 5.5f)
                curveToRelative(-0.16f, 0f, -0.3f, 0.36f, -0.39f, 0.91f)
                curveToRelative(-0.05f, 0.31f, -0.08f, 0.68f, -0.1f, 1.09f)
                horizontalLineToRelative(0.98f)
                curveToRelative(-0.02f, -0.4f, -0.05f, -0.78f, -0.1f, -1.09f)
                curveToRelative(-0.1f, -0.55f, -0.23f, -0.91f, -0.39f, -0.91f)
                close()
                moveToRelative(-1.33f, 0.54f)
                arcTo(9.5f, 9.5f, 0f, false, false, 6.5f, 7.5f)
                horizontalLineToRelative(-0.96f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.7f, 5.86f)
                arcToRelative(5.2f, 5.2f, 0f, false, false, -0.03f, 0.18f)
                close()
                moveToRelative(0.03f, 4.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.55f, 8.5f)
                horizontalLineToRelative(0.96f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 0.2f, 1.64f)
                close()
                moveToRelative(1.69f, -0.55f)
                curveToRelative(0.05f, -0.31f, 0.08f, -0.68f, 0.1f, -1.09f)
                horizontalLineToRelative(-0.98f)
                curveToRelative(0.02f, 0.4f, 0.05f, 0.78f, 0.1f, 1.09f)
                curveToRelative(0.1f, 0.55f, 0.23f, 0.91f, 0.39f, 0.91f)
                reflectiveCurveToRelative(0.3f, -0.36f, 0.39f, -0.91f)
                close()
                moveToRelative(0.94f, 0.37f)
                curveToRelative(0.09f, -0.4f, 0.14f, -0.91f, 0.16f, -1.46f)
                horizontalLineToRelative(0.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.15f, 1.64f)
                lineToRelative(0.03f, -0.18f)
                close()
                moveToRelative(-0.03f, -4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.15f, 1.64f)
                horizontalLineToRelative(-0.96f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -0.2f, -1.64f)
                close()
                moveTo(8f, 11.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
            }
        }.build()
        return _ShieldGlobe16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldGlobe16: ImageVector? = null
