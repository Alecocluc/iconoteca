package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonRunning20: ImageVector
    get() {
        if (_PersonRunning20 != null) {
            return _PersonRunning20!!
        }
        _PersonRunning20 = ImageVector.Builder(
            name = "PersonRunning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4.5f)
                arcToRelative(2f, 2f, 0f, true, true, 2.61f, 1.9f)
                lineToRelative(1.6f, 1.6f)
                horizontalLineToRelative(1.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-3.22f)
                curveToRelative(-0.63f, 0f, -1.24f, -0.25f, -1.68f, -0.7f)
                lineToRelative(-0.1f, -0.1f)
                lineToRelative(-1.04f, 1.05f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(0.09f, 0.09f, 0.14f, 0.22f, 0.14f, 0.35f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-1.8f)
                lineToRelative(-1.55f, -1.54f)
                lineToRelative(-1f, 0.75f)
                curveToRelative(-0.5f, 0.38f, -1.13f, 0.59f, -1.76f, 0.59f)
                horizontalLineTo(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(4.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 4.5f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _PersonRunning20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRunning20: ImageVector? = null
