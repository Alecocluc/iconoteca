package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageDismiss20: ImageVector
    get() {
        if (_ImageDismiss20 != null) {
            return _ImageDismiss20!!
        }
        _ImageDismiss20 = ImageVector.Builder(
            name = "ImageDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.65f, 11.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.38f, 5.3f)
                curveToRelative(-0.49f, 0.35f, -1.08f, 0.55f, -1.73f, 0.55f)
                horizontalLineTo(6f)
                curveToRelative(-0.65f, 0f, -1.24f, -0.2f, -1.73f, -0.55f)
                lineToRelative(5.38f, -5.3f)
                close()
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, -0.2f, 1.25f, -0.56f, 1.74f)
                lineToRelative(-5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-5.4f, 5.3f)
                curveTo(3.22f, 15.25f, 3f, 14.64f, 3f, 14f)
                verticalLineToRelative(-3.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 10.4f, 3f)
                horizontalLineTo(14f)
                close()
                moveTo(5.5f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(7f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(-5.15f, -2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(5.5f, 4.79f)
                lineTo(4.35f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.79f, 5.5f)
                lineTo(3.65f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(5.5f, 6.21f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(6.21f, 5.5f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ImageDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageDismiss20: ImageVector? = null
