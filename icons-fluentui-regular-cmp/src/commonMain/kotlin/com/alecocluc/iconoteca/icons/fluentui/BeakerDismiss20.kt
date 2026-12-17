package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BeakerDismiss20: ImageVector
    get() {
        if (_BeakerDismiss20 != null) {
            return _BeakerDismiss20!!
        }
        _BeakerDismiss20 = ImageVector.Builder(
            name = "BeakerDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.68f)
                curveToRelative(0f, 0.18f, 0.02f, 0.35f, 0.04f, 0.52f)
                curveToRelative(-0.33f, 0.09f, -0.65f, 0.2f, -0.95f, 0.35f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.09f, -0.87f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.69f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.54f, 2.13f)
                lineTo(6.82f, 12f)
                horizontalLineTo(9.6f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(6.29f)
                lineToRelative(-1.22f, 2.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.74f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, -2.21f)
                lineToRelative(2.4f, -4.44f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.41f, -1.66f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(5f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-3.8f, 0f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                close()
            }
        }.build()
        return _BeakerDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerDismiss20: ImageVector? = null
