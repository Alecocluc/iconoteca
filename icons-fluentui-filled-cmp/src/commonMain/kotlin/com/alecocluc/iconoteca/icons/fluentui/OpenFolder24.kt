package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OpenFolder24: ImageVector
    get() {
        if (_OpenFolder24 != null) {
            return _OpenFolder24!!
        }
        _OpenFolder24 = ImageVector.Builder(
            name = "OpenFolder24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                horizontalLineToRelative(10.5f)
                curveToRelative(2f, 0f, 3.64f, 1.57f, 3.75f, 3.55f)
                verticalLineToRelative(4.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.49f, 0.1f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -1.19f, -0.93f, -2.16f, -2.1f, -2.24f)
                horizontalLineToRelative(-0.16f)
                lineTo(6.75f, 4.5f)
                curveToRelative(-1.18f, 0f, -2.15f, 0.9f, -2.25f, 2.06f)
                verticalLineToRelative(10.69f)
                curveToRelative(0f, 1.2f, 0.93f, 2.17f, 2.1f, 2.25f)
                horizontalLineToRelative(4.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                curveToRelative(-2f, 0f, -3.64f, -1.57f, -3.75f, -3.55f)
                verticalLineTo(6.55f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.55f, 3f)
                lineToRelative(0.2f, -0.01f)
                close()
                moveToRelative(3.2f, 6f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 0.11f, 2f)
                horizontalLineToRelative(-3.69f)
                lineToRelative(6.54f, 6.54f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(11f, 12.4f)
                verticalLineToRelative(3.6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 0.99f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineToRelative(-6.2f)
                lineToRelative(0.02f, -0.1f)
                verticalLineToRelative(-0.05f)
                lineToRelative(0.03f, -0.07f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(0.07f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.14f, -0.19f)
                lineToRelative(0.11f, -0.1f)
                lineToRelative(0.12f, -0.07f)
                lineToRelative(0.1f, -0.05f)
                lineToRelative(0.1f, -0.03f)
                lineToRelative(0.1f, -0.02f)
                lineToRelative(0.12f, -0.02f)
                horizontalLineTo(16f)
                horizontalLineTo(9.94f)
                close()
            }
        }.build()
        return _OpenFolder24!!
    }

@Suppress("ObjectPropertyName")
private var _OpenFolder24: ImageVector? = null
