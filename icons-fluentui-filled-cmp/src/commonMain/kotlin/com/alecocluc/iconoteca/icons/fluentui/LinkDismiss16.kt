package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkDismiss16: ImageVector
    get() {
        if (_LinkDismiss16 != null) {
            return _LinkDismiss16!!
        }
        _LinkDismiss16 = ImageVector.Builder(
            name = "LinkDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.27f, 3f)
                horizontalLineToRelative(-0.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(0.67f)
                curveToRelative(0.93f, 0.07f, 1.7f, 0.7f, 1.98f, 1.57f)
                curveToRelative(0.56f, 0.1f, 1.1f, 0.28f, 1.6f, 0.53f)
                curveToRelative(-0.08f, -2f, -1.72f, -3.6f, -3.73f, -3.6f)
                close()
                moveToRelative(-3.7f, 6.07f)
                curveToRelative(-0.23f, 0.45f, -0.39f, 0.93f, -0.48f, 1.43f)
                horizontalLineToRelative(-0.34f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.2f, -7.5f)
                horizontalLineToRelative(0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.25f, 2.25f, 0f, false, false, 5.6f, 9f)
                horizontalLineToRelative(0.65f)
                curveToRelative(0.11f, 0f, 0.22f, 0.03f, 0.31f, 0.07f)
                close()
                moveToRelative(4.01f, -3f)
                curveToRelative(-1.1f, 0.2f, -2.08f, 0.7f, -2.85f, 1.43f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                curveToRelative(0.12f, 0f, 0.23f, 0.03f, 0.33f, 0.08f)
                close()
                moveTo(11.5f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(1.85f, -6.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.14f, 1.15f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.15f, -1.14f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _LinkDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkDismiss16: ImageVector? = null
