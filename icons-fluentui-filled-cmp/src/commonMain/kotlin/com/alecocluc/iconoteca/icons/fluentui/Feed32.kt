package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Feed32: ImageVector
    get() {
        if (_Feed32 != null) {
            return _Feed32!!
        }
        _Feed32 = ImageVector.Builder(
            name = "Feed32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 29f)
                verticalLineToRelative(-0.02f)
                lineToRelative(0.3f, 0.02f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, 3f, -2.49f)
                lineToRelative(0.64f, -3.51f)
                horizontalLineToRelative(2.81f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.84f)
                arcToRelative(2.91f, 2.91f, 0f, false, false, -3f, -2.9f)
                verticalLineTo(8f)
                horizontalLineToRelative(-7.73f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineTo(24.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 29f)
                horizontalLineTo(20f)
                close()
                moveToRelative(-0.73f, -19f)
                horizontalLineToRelative(5.06f)
                curveToRelative(-0.04f, 0.12f, -0.08f, 0.25f, -0.1f, 0.38f)
                lineToRelative(-2.9f, 15.77f)
                arcToRelative(1.04f, 1.04f, 0f, false, true, -2.06f, -0.19f)
                verticalLineTo(10f)
                close()
                moveTo(7f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 5f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _Feed32!!
    }

@Suppress("ObjectPropertyName")
private var _Feed32: ImageVector? = null
