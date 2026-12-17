package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendCopy24: ImageVector
    get() {
        if (_SendCopy24 != null) {
            return _SendCopy24!!
        }
        _SendCopy24 = ImageVector.Builder(
            name = "SendCopy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(17f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.27f, 5.5f)
                horizontalLineTo(8.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2.01f)
                horizontalLineToRelative(2.4f)
                lineToRelative(0.05f, 0.01f)
                horizontalLineToRelative(7.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.3f)
                verticalLineToRelative(-4.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-3f, -2.01f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineToRelative(6.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.34f, 2.5f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 17.15f)
                verticalLineTo(10.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.1f)
                verticalLineToRelative(6.6f)
                curveToRelative(0f, 0.24f, 0.17f, 0.45f, 0.4f, 0.49f)
                horizontalLineToRelative(10.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.49f, -0.4f)
                verticalLineToRelative(-6.6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(6.3f, 5.79f)
                lineToRelative(3.49f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.5f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-1.8f, -1.8f)
                lineToRelative(0.01f, 8.84f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineToRelative(-0.12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(5.41f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(3.5f, -3.5f)
                lineToRelative(-3.5f, 3.5f)
                close()
            }
        }.build()
        return _SendCopy24!!
    }

@Suppress("ObjectPropertyName")
private var _SendCopy24: ImageVector? = null
