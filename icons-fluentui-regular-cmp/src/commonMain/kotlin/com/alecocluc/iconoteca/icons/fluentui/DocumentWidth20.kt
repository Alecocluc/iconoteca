package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentWidth20: ImageVector
    get() {
        if (_DocumentWidth20 != null) {
            return _DocumentWidth20!!
        }
        _DocumentWidth20 = ImageVector.Builder(
            name = "DocumentWidth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.88f, 7.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.7f)
                lineToRelative(-1f, 0.88f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(2.83f)
                lineToRelative(1f, 0.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.66f, 0.75f)
                lineToRelative(-2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.75f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.04f)
                close()
                moveTo(17.17f, 10f)
                lineToRelative(-1f, 0.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.75f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.75f)
                lineToRelative(-2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0.75f)
                lineToRelative(1f, 0.87f)
                horizontalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.67f)
                close()
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(0.02f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 6.34f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.98f, 1.16f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                close()
                moveToRelative(-0.37f, 8.24f)
                curveToRelative(0.19f, -0.22f, 0.3f, -0.48f, 0.35f, -0.74f)
                horizontalLineTo(5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.98f, 1.16f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3.34f)
                curveToRelative(0.24f, -0.08f, 0.45f, -0.22f, 0.63f, -0.42f)
                close()
            }
        }.build()
        return _DocumentWidth20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWidth20: ImageVector? = null
