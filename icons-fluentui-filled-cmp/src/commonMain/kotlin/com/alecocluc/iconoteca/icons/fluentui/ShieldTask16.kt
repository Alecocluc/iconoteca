package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldTask16: ImageVector
    get() {
        if (_ShieldTask16 != null) {
            return _ShieldTask16!!
        }
        _ShieldTask16 = ImageVector.Builder(
            name = "ShieldTask16",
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
                moveToRelative(2.5f, 4f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(7.5f, 8.79f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ShieldTask16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldTask16: ImageVector? = null
