package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldError16: ImageVector
    get() {
        if (_ShieldError16 != null) {
            return _ShieldError16!!
        }
        _ShieldError16 = ImageVector.Builder(
            name = "ShieldError16",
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
                moveTo(8.5f, 5.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 6f)
                arcTo(0.75f, 0.75f, 0f, true, true, 8f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _ShieldError16!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError16: ImageVector? = null
