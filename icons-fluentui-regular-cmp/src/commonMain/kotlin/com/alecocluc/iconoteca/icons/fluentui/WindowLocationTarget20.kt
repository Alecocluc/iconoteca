package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowLocationTarget20: ImageVector
    get() {
        if (_WindowLocationTarget20 != null) {
            return _WindowLocationTarget20!!
        }
        _WindowLocationTarget20 = ImageVector.Builder(
            name = "WindowLocationTarget20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(4.76f)
                curveToRelative(-0.3f, -0.2f, -0.64f, -0.38f, -1f, -0.5f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.26f)
                curveToRelative(0.12f, 0.36f, 0.3f, 0.7f, 0.5f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(11.06f, 9.33f)
                arcToRelative(1f, 1f, 0f, true, true, -1.12f, -1.66f)
                arcToRelative(1f, 1f, 0f, false, true, 1.12f, 1.66f)
                close()
                moveTo(17.95f, 14f)
                horizontalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 15f, 17.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 11.05f, 15f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 14f, 11.05f)
                verticalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 17.95f, 14f)
                close()
                moveToRelative(-3.2f, 2.99f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -0.5f, -4.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.5f, 4.98f)
                close()
            }
        }.build()
        return _WindowLocationTarget20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowLocationTarget20: ImageVector? = null
