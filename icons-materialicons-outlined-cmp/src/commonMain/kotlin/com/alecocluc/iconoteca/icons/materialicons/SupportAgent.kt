package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SupportAgent: ImageVector
    get() {
        if (_SupportAgent != null) {
            return _SupportAgent!!
        }
        _SupportAgent = ImageVector.Builder(
            name = "SupportAgent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12.22f)
                curveTo(21f, 6.73f, 16.74f, 3f, 12f, 3f)
                curveToRelative(-4.69f, 0f, -9f, 3.65f, -9f, 9.28f)
                curveToRelative(-0.6f, 0.34f, -1f, 0.98f, -1f, 1.72f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-6.1f)
                curveToRelative(0f, -3.87f, 3.13f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.13f, 7f, 7f)
                verticalLineTo(19f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-1.22f)
                curveToRelative(0.59f, -0.31f, 1f, -0.92f, 1f, -1.64f)
                verticalLineToRelative(-2.3f)
                curveToRelative(0f, -0.7f, -0.41f, -1.31f, -1f, -1.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 11.03f)
                arcTo(6.04f, 6.04f, 0f, false, false, 12.05f, 6f)
                curveToRelative(-3.03f, 0f, -6.29f, 2.51f, -6.03f, 6.45f)
                arcToRelative(8.075f, 8.075f, 0f, false, false, 4.86f, -5.89f)
                curveToRelative(1.31f, 2.63f, 4f, 4.44f, 7.12f, 4.47f)
                close()
            }
        }.build()
        return _SupportAgent!!
    }

@Suppress("ObjectPropertyName")
private var _SupportAgent: ImageVector? = null
