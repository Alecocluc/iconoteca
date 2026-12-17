package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Feed32: ImageVector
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
                moveTo(5.25f, 5f)
                curveTo(4.56f, 5f, 4f, 5.56f, 4f, 6.25f)
                verticalLineTo(24.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(10.95f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, -0.18f, -1.04f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(5.25f)
                close()
                moveTo(20f, 28.98f)
                verticalLineTo(29f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 24.5f)
                verticalLineTo(6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(10.77f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(7.82f)
                curveTo(28.69f, 8f, 30f, 9.3f, 30f, 10.91f)
                verticalLineToRelative(8.84f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-2.81f)
                lineToRelative(-0.65f, 3.51f)
                arcTo(3.04f, 3.04f, 0f, false, true, 20f, 28.98f)
                close()
                moveTo(24.33f, 10f)
                horizontalLineToRelative(-5.06f)
                verticalLineToRelative(15.96f)
                arcToRelative(1.04f, 1.04f, 0f, false, false, 2.05f, 0.2f)
                lineToRelative(2.9f, -15.78f)
                lineToRelative(0.1f, -0.38f)
                close()
                moveToRelative(-0.02f, 11f)
                horizontalLineToRelative(2.44f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-8.84f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, -1.8f, -0.17f)
                lineTo(24.3f, 21f)
                close()
                moveTo(8f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _Feed32!!
    }

@Suppress("ObjectPropertyName")
private var _Feed32: ImageVector? = null
