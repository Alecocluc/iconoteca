package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EyeLines28: ImageVector
    get() {
        if (_EyeLines28 != null) {
            return _EyeLines28!!
        }
        _EyeLines28 = ImageVector.Builder(
            name = "EyeLines28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.04f, 5.5f)
                curveTo(9.66f, 4.6f, 11.64f, 4f, 14f, 4f)
                curveToRelative(4.25f, 0f, 7.26f, 1.95f, 9.18f, 4.08f)
                arcToRelative(13.45f, 13.45f, 0f, false, true, 2.11f, 3.11f)
                curveToRelative(0.23f, 0.47f, 0.4f, 0.91f, 0.52f, 1.3f)
                curveToRelative(0.11f, 0.36f, 0.19f, 0.72f, 0.19f, 1.01f)
                curveToRelative(0f, 0.52f, -0.23f, 1.37f, -0.64f, 2.29f)
                arcTo(12f, 12f, 0f, false, true, 14f, 23f)
                curveToRelative(-2.48f, 0f, -4.51f, -0.6f, -6.15f, -1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6.33f)
                curveToRelative(-0.6f, -0.47f, -1.14f, -0.98f, -1.6f, -1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                verticalLineTo(8f)
                horizontalLineTo(4.89f)
                curveToRelative(0.48f, -0.52f, 1.02f, -1.03f, 1.63f, -1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8.04f)
                close()
                moveTo(14f, 9f)
                horizontalLineTo(4.05f)
                curveToRelative(-0.38f, 0.51f, -0.7f, 1.02f, -0.98f, 1.5f)
                horizontalLineToRelative(7.58f)
                arcTo(4.49f, 4.49f, 0f, false, true, 14f, 9f)
                close()
                moveToRelative(-4.03f, 2.5f)
                horizontalLineToRelative(-7.4f)
                arcToRelative(8.81f, 8.81f, 0f, false, false, -0.51f, 1.5f)
                horizontalLineToRelative(7.47f)
                curveToRelative(0.06f, -0.53f, 0.2f, -1.04f, 0.44f, -1.5f)
                close()
                moveTo(9.53f, 14f)
                horizontalLineTo(2.05f)
                curveToRelative(0.08f, 0.42f, 0.23f, 0.94f, 0.46f, 1.5f)
                horizontalLineToRelative(7.46f)
                arcToRelative(4.47f, 4.47f, 0f, false, true, -0.44f, -1.5f)
                close()
                moveToRelative(1.12f, 2.5f)
                horizontalLineTo(2.98f)
                curveToRelative(0.26f, 0.48f, 0.57f, 0.99f, 0.94f, 1.5f)
                horizontalLineTo(14f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -3.35f, -1.5f)
                close()
            }
        }.build()
        return _EyeLines28!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines28: ImageVector? = null
