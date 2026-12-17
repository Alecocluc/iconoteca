package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonKey32: ImageVector
    get() {
        if (_PersonKey32 != null) {
            return _PersonKey32!!
        }
        _PersonKey32 = ImageVector.Builder(
            name = "PersonKey32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcToRelative(15.09f, 15.09f, 0f, false, false, 6.82f, 2.14f)
                verticalLineTo(28.2f)
                curveToRelative(0f, -0.1f, 0f, -0.19f, 0.02f, -0.28f)
                curveToRelative(-2.27f, -0.2f, -4.27f, -0.88f, -5.76f, -1.82f)
                curveTo(6.94f, 24.95f, 6f, 23.47f, 6f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(12.08f)
                curveToRelative(0.1f, -0.69f, 0.32f, -1.37f, 0.65f, -2f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(22.04f, 6.54f)
                arcTo(5f, 5f, 0f, false, true, 25f, 25.9f)
                verticalLineToRelative(0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(5.15f, -5.15f)
                arcToRelative(5f, 5f, 0f, true, true, 8.24f, 1.84f)
                close()
                moveToRelative(-2.83f, -4.25f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, -1.41f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, 1.41f)
                close()
            }
        }.build()
        return _PersonKey32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonKey32: ImageVector? = null
