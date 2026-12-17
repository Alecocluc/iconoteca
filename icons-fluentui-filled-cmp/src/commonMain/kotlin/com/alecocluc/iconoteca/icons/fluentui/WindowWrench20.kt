package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowWrench20: ImageVector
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
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2.05f)
                curveToRelative(0.07f, -0.35f, 0.22f, -0.7f, 0.44f, -1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.03f)
                curveToRelative(0.44f, 0.05f, 0.79f, 0.28f, 1f, 0.6f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(6.17f, 10.7f)
                arcTo(3.52f, 3.52f, 0f, false, true, 16f, 9.05f)
                curveToRelative(0.14f, 0.05f, 0.22f, 0.17f, 0.24f, 0.31f)
                verticalLineToRelative(0.15f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.14f, 0.26f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.13f, 2.13f)
                lineToRelative(0.97f, -0.97f)
                curveToRelative(0.27f, -0.26f, 0.7f, -0.16f, 0.75f, 0.2f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -4.68f, 3.73f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.13f, -2.13f)
                lineToRelative(2.73f, -2.73f)
                close()
            }
        }.build()
        return _WindowWrench20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench20: ImageVector? = null
