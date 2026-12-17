package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkDismiss16: ImageVector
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
                moveTo(10.5f, 3f)
                horizontalLineTo(9.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(1.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.32f, 2.2f)
                curveToRelative(0.36f, 0.1f, 0.7f, 0.23f, 1.02f, 0.4f)
                verticalLineToRelative(-0.1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.5f, 3f)
                close()
                moveTo(6.6f, 9f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.2f, -7f)
                horizontalLineToRelative(1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.16f, 5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 0f)
                close()
                moveToRelative(4.12f, -2.95f)
                curveToRelative(-0.88f, 0.13f, -1.69f, 0.46f, -2.38f, 0.95f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.22f, 0.05f)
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
