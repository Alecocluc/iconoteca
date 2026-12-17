package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowWrench20: ImageVector
    get() {
        if (_WindowWrench20 != null) {
            return _WindowWrench20!!
        }
        _WindowWrench20 = ImageVector.Builder(
            name = "WindowWrench20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2.62f)
                arcToRelative(1.38f, 1.38f, 0f, false, false, -1f, -0.59f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.5f)
                curveToRelative(-0.23f, 0.3f, -0.38f, 0.65f, -0.45f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10.24f, 5.36f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.35f, -0.34f)
                arcToRelative(3.51f, 3.51f, 0f, false, false, -3.72f, 4.68f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.13f, 0f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(3.52f, 3.52f, 0f, false, false, 4.68f, -3.72f)
                curveToRelative(-0.05f, -0.37f, -0.48f, -0.47f, -0.75f, -0.21f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, -1.26f, 0.43f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.87f, -2.56f)
                lineToRelative(0.97f, -0.97f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, 0.14f, -0.4f)
                close()
            }
        }.build()
        return _WindowWrench20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench20: ImageVector? = null
