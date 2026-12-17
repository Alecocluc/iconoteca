package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallForward28: ImageVector
    get() {
        if (_CallForward28 != null) {
            return _CallForward28!!
        }
        _CallForward28 = ImageVector.Builder(
            name = "CallForward28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.88f, 3.8f)
                curveTo(9f, 2.3f, 10.98f, 2.2f, 12.6f, 2.96f)
                lineToRelative(0.9f, 0.42f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.25f, 2.42f)
                lineTo(14.35f, 8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.6f, 2.64f)
                lineToRelative(-1.47f, 0.27f)
                arcToRelative(0.64f, 0.64f, 0f, false, false, -0.5f, 0.4f)
                curveToRelative(-0.6f, 1.63f, -0.41f, 3.99f, 0.24f, 5.62f)
                curveToRelative(0.08f, 0.22f, 0.29f, 0.37f, 0.54f, 0.4f)
                lineToRelative(1.04f, 0.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.77f, 2.67f)
                lineToRelative(0.36f, 2.02f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.34f, 2.45f)
                lineToRelative(-1.22f, 0.53f)
                curveToRelative(-1.67f, 0.71f, -3.68f, 0.5f, -4.7f, -1.1f)
                curveTo(6.3f, 22.17f, 5f, 18.99f, 5f, 14f)
                curveTo(5f, 8.86f, 6.53f, 5.64f, 7.88f, 3.8f)
                close()
                moveToRelative(11.9f, 4.92f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(21.94f, 13f)
                horizontalLineToRelative(-8.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.19f)
                lineToRelative(-3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4.5f, -4.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4.5f, -4.5f)
                close()
            }
        }.build()
        return _CallForward28!!
    }

@Suppress("ObjectPropertyName")
private var _CallForward28: ImageVector? = null
