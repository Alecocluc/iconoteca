package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallForward16: ImageVector
    get() {
        if (_CallForward16 != null) {
            return _CallForward16!!
        }
        _CallForward16 = ImageVector.Builder(
            name = "CallForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.7f, 1.17f)
                lineToRelative(-0.75f, -0.13f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -2.07f, 0.7f)
                curveTo(2.62f, 3.13f, 2f, 5.27f, 2f, 8.18f)
                curveToRelative(0f, 2.91f, 0.64f, 5f, 1.9f, 6.24f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, 2.07f, 0.5f)
                lineToRelative(0.75f, -0.21f)
                curveToRelative(0.7f, -0.2f, 1.18f, -0.89f, 1.1f, -1.6f)
                lineToRelative(-0.14f, -1.42f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -1.13f, -1.2f)
                lineToRelative(-1.6f, -0.27f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -0.14f, -4.36f)
                lineToRelative(1.72f, -0.45f)
                curveToRelative(0.61f, -0.15f, 1.07f, -0.69f, 1.14f, -1.31f)
                lineToRelative(0.14f, -1.43f)
                curveToRelative(0.07f, -0.72f, -0.4f, -1.36f, -1.1f, -1.49f)
                close()
                moveToRelative(5.15f, 2.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(13.29f, 7f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
            }
        }.build()
        return _CallForward16!!
    }

@Suppress("ObjectPropertyName")
private var _CallForward16: ImageVector? = null
