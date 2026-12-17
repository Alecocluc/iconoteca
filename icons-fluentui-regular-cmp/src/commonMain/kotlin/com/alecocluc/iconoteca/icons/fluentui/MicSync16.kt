package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicSync16: ImageVector
    get() {
        if (_MicSync16 != null) {
            return _MicSync16!!
        }
        _MicSync16 = ImageVector.Builder(
            name = "MicSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.15f)
                arcToRelative(3.01f, 3.01f, 0f, false, false, 3.62f, -0.48f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.39f, 0.33f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(-6f, -3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.04f, 3.18f)
                curveToRelative(0.05f, 0.4f, 0.15f, 0.8f, 0.28f, 1.16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(4f, -5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 4.5f)
                verticalLineToRelative(0.7f)
                curveToRelative(-0.35f, 0.1f, -0.68f, 0.24f, -1f, 0.4f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.31f, 0.1f, 0.6f, 0.25f, 0.84f)
                curveToRelative(-0.11f, 0.37f, -0.2f, 0.77f, -0.23f, 1.17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 8f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                close()
                moveToRelative(6f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.15f)
                arcToRelative(3f, 3f, 0f, false, false, -3.62f, 0.48f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                arcTo(2f, 2f, 0f, false, true, 11.48f, 9f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _MicSync16!!
    }

@Suppress("ObjectPropertyName")
private var _MicSync16: ImageVector? = null
