package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallEnd28: ImageVector
    get() {
        if (_CallEnd28 != null) {
            return _CallEnd28!!
        }
        _CallEnd28 = ImageVector.Builder(
            name = "CallEnd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.86f, 13.36f)
                lineToRelative(0.7f, 3.53f)
                curveToRelative(0.19f, 0.91f, 0.9f, 1.62f, 1.82f, 1.78f)
                lineToRelative(2.88f, 0.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.15f, -2.1f)
                lineToRelative(0.37f, -1.63f)
                curveToRelative(0.49f, -2.1f, -0.38f, -4.4f, -2.53f, -5.25f)
                curveToRelative(-2.1f, -0.83f, -5.28f, -1.7f, -9.25f, -1.69f)
                curveToRelative(-3.95f, 0.01f, -7.1f, 0.88f, -9.21f, 1.7f)
                curveToRelative(-2.17f, 0.83f, -3.06f, 3.15f, -2.57f, 5.26f)
                lineToRelative(0.37f, 1.61f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.15f, 2.1f)
                lineToRelative(2.88f, -0.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.82f, -1.78f)
                lineToRelative(0.7f, -3.53f)
                arcTo(15.3f, 15.3f, 0f, false, true, 14f, 13f)
                arcToRelative(12.5f, 12.5f, 0f, false, true, 2.86f, 0.36f)
                close()
            }
        }.build()
        return _CallEnd28!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd28: ImageVector? = null
