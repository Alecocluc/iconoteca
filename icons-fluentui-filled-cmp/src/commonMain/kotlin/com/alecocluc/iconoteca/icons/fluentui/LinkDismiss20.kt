package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkDismiss20: ImageVector
    get() {
        if (_LinkDismiss20 != null) {
            return _LinkDismiss20!!
        }
        _LinkDismiss20 = ImageVector.Builder(
            name = "LinkDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, 3.52f, 5.9f)
                curveToRelative(-0.42f, -0.27f, -0.87f, -0.5f, -1.36f, -0.64f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, -3.75f)
                lineTo(14f, 5.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(14f)
                close()
                moveTo(8f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.16f, 5f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -0.2f, -8f)
                horizontalLineTo(8f)
                close()
                moveTo(6.25f, 7.25f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.73f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.07f, 1.05f)
                lineToRelative(-1.06f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.05f, 1.07f)
                lineToRelative(-1.06f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.07f, -1.05f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.05f, -1.07f)
                lineToRelative(1.06f, -1.06f)
                close()
            }
        }.build()
        return _LinkDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkDismiss20: ImageVector? = null
