package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowWrench24: ImageVector
    get() {
        if (_WindowWrench24 != null) {
            return _WindowWrench24!!
        }
        _WindowWrench24 = ImageVector.Builder(
            name = "WindowWrench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.66f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -0.99f, -0.8f)
                arcToRelative(5.08f, 5.08f, 0f, false, false, -0.51f, -0.08f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.68f)
                lineToRelative(-0.19f, 0.19f)
                curveToRelative(-0.37f, 0.37f, -0.6f, 0.83f, -0.7f, 1.31f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(16.5f, 0f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(12.07f, 21f)
                curveToRelative(0.08f, -0.22f, 0.2f, -0.43f, 0.38f, -0.6f)
                lineToRelative(2.73f, -2.74f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, 4.62f, -5.57f)
                curveToRelative(0.21f, 0.05f, 0.33f, 0.23f, 0.33f, 0.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                lineToRelative(-1.9f, 1.9f)
                arcToRelative(1.53f, 1.53f, 0f, false, false, 2.16f, 2.16f)
                lineToRelative(1.9f, -1.9f)
                curveToRelative(0.26f, -0.26f, 0.69f, -0.17f, 0.77f, 0.18f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -5.57f, 4.62f)
                lineToRelative(-2.73f, 2.73f)
                arcTo(1.53f, 1.53f, 0f, false, true, 12.07f, 21f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(0.15f)
                lineToRelative(-0.12f, -0.03f)
                lineToRelative(-0.03f, 0.03f)
                close()
            }
        }.build()
        return _WindowWrench24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench24: ImageVector? = null
