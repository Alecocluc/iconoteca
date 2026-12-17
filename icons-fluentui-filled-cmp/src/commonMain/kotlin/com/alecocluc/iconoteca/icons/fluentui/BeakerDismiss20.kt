package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerDismiss20: ImageVector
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
                moveTo(5.5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.68f)
                curveToRelative(0f, 0.18f, 0.02f, 0.35f, 0.04f, 0.52f)
                arcTo(5.51f, 5.51f, 0f, false, false, 9.6f, 12f)
                horizontalLineTo(5.68f)
                lineToRelative(0.9f, -1.65f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.41f, -1.66f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(3.5f, 11f)
                curveToRelative(0f, -0.52f, 0.07f, -1.02f, 0.2f, -1.5f)
                horizontalLineTo(5.16f)
                lineToRelative(-0.97f, 1.79f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                curveToRelative(-0.38f, -0.75f, -0.6f, -1.6f, -0.6f, -2.5f)
                close()
                moveToRelative(10f, 0f)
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
