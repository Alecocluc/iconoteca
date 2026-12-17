package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowWrench16: ImageVector
    get() {
        if (_WindowWrench16 != null) {
            return _WindowWrench16!!
        }
        _WindowWrench16 = ImageVector.Builder(
            name = "WindowWrench16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(0.55f)
                curveToRelative(0.07f, -0.35f, 0.22f, -0.7f, 0.44f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(6.65f)
                arcTo(4.51f, 4.51f, 0f, false, true, 13f, 5.03f)
                curveToRelative(0.43f, 0.05f, 0.78f, 0.28f, 0.99f, 0.6f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(4.67f, 8.7f)
                arcTo(3.52f, 3.52f, 0f, false, true, 13f, 6.05f)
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
        return _WindowWrench16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench16: ImageVector? = null
