package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldError32: ImageVector
    get() {
        if (_ShieldError32 != null) {
            return _ShieldError32!!
        }
        _ShieldError32 = ImageVector.Builder(
            name = "ShieldError32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.45f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, false, 28.1f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 1f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.88f, -2.12f, 7.17f, -4.7f, 9.55f)
                curveToRelative(-2.57f, 2.37f, -5.74f, 3.97f, -8.12f, 4.41f)
                lineTo(16f, 30f)
                lineToRelative(-0.18f, -0.04f)
                curveToRelative(-2.38f, -0.44f, -5.55f, -2.04f, -8.12f, -4.41f)
                curveTo(5.12f, 23.17f, 3f, 19.88f, 3f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -1f)
                curveToRelative(4.78f, -0.47f, 8.63f, -2.39f, 11.55f, -4.33f)
                close()
                moveTo(16f, 21.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(16f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _ShieldError32!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError32: ImageVector? = null
