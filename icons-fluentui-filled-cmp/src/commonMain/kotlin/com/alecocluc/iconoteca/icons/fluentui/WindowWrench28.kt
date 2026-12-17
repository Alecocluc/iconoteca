package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowWrench28: ImageVector
    get() {
        if (_WindowWrench28 != null) {
            return _WindowWrench28!!
        }
        _WindowWrench28 = ImageVector.Builder(
            name = "WindowWrench28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.8f, 3.8f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(7.75f)
                horizontalLineToRelative(-0.05f)
                arcToRelative(2.45f, 2.45f, 0f, false, false, -1.45f, -1.4f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(11.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(6.65f)
                arcTo(3f, 3f, 0f, false, false, 13f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.8f, 3.8f, 0f, false, true, 6.75f, 3f)
                close()
                moveTo(14f, 25f)
                arcToRelative(2f, 2f, 0f, false, false, 3.41f, 1.41f)
                lineToRelative(3.65f, -3.64f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 5.9f, -4.92f)
                curveToRelative(-0.06f, -0.37f, -0.5f, -0.48f, -0.76f, -0.22f)
                lineToRelative(-1.79f, 1.78f)
                arcToRelative(2f, 2f, 0f, true, true, -2.82f, -2.82f)
                lineToRelative(1.78f, -1.79f)
                curveToRelative(0.26f, -0.26f, 0.15f, -0.7f, -0.22f, -0.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.92f, 5.89f)
                lineToRelative(-3.64f, 3.64f)
                arcTo(2f, 2f, 0f, false, false, 14f, 25f)
                close()
            }
        }.build()
        return _WindowWrench28!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench28: ImageVector? = null
