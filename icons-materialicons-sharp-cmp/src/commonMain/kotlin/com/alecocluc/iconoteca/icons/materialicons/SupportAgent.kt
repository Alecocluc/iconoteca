package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SupportAgent: ImageVector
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
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.99f, 12f)
                curveToRelative(-0.11f, -5.37f, -4.31f, -9f, -8.99f, -9f)
                curveToRelative(-4.61f, 0f, -8.85f, 3.53f, -8.99f, 9f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-5.81f)
                curveToRelative(0f, -3.83f, 2.95f, -7.18f, 6.78f, -7.29f)
                arcToRelative(7.007f, 7.007f, 0f, false, true, 7.22f, 7f)
                verticalLineTo(19f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-1.01f)
                close()
            }
        }.build()
        return _SupportAgent!!
    }

@Suppress("ObjectPropertyName")
private var _SupportAgent: ImageVector? = null
