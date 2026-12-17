package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NavigationLocationTarget20: ImageVector
    get() {
        if (_NavigationLocationTarget20 != null) {
            return _NavigationLocationTarget20!!
        }
        _NavigationLocationTarget20 = ImageVector.Builder(
            name = "NavigationLocationTarget20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(10.2f)
                curveToRelative(0.4f, -0.32f, 0.84f, -0.56f, 1.32f, -0.73f)
                curveToRelative(0.01f, -0.1f, 0.04f, -0.18f, 0.07f, -0.27f)
                horizontalLineTo(2.5f)
                close()
                moveToRelative(7.86f, 5.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.27f, -0.48f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(8.77f)
                verticalLineToRelative(-0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.91f, -0.5f)
                close()
                moveToRelative(5.14f, 0.02f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, -1.5f)
                horizontalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, false, 16f, 11.05f)
                verticalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, false, 12.05f, 14f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, false, 15f, 17.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, false, 18.95f, 15f)
                horizontalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-2.23f, 2.27f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -3.54f, -3.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 3.54f)
                close()
            }
        }.build()
        return _NavigationLocationTarget20!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationLocationTarget20: ImageVector? = null
