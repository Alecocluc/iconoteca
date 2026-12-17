package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodePy16: ImageVector
    get() {
        if (_CodePy16 != null) {
            return _CodePy16!!
        }
        _CodePy16 = ImageVector.Builder(
            name = "CodePy16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.44f, 3.9f)
                curveToRelative(0.08f, 0.05f, 0.15f, 0.12f, 0.2f, 0.2f)
                curveToRelative(0.05f, 0.1f, 0.08f, 0.19f, 0.1f, 0.28f)
                verticalLineToRelative(0.3f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.13f, 0.26f)
                lineToRelative(-2.36f, 3.3f)
                verticalLineToRelative(3.26f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.75f, 0.75f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(8.24f)
                lineToRelative(-2.36f, -3.3f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -0.13f, -0.56f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0.87f, -0.62f)
                curveToRelative(0.1f, 0.02f, 0.19f, 0.05f, 0.27f, 0.1f)
                curveToRelative(0.08f, 0.06f, 0.16f, 0.13f, 0.21f, 0.2f)
                lineToRelative(1.89f, 2.65f)
                lineToRelative(1.89f, -2.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.17f)
                close()
                moveTo(3.5f, 3.74f)
                horizontalLineToRelative(2.25f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 2.5f, 2.5f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.75f, 0.75f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 3.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _CodePy16!!
    }

@Suppress("ObjectPropertyName")
private var _CodePy16: ImageVector? = null
