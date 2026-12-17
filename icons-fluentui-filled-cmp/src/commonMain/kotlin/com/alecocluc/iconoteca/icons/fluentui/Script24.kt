package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Script24: ImageVector
    get() {
        if (_Script24 != null) {
            return _Script24!!
        }
        _Script24 = ImageVector.Builder(
            name = "Script24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2.04f)
                verticalLineTo(2f)
                horizontalLineTo(7.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 5.25f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.27f, 1.1f, 2.25f, 2.53f, 2.25f)
                curveToRelative(1.29f, 0f, 2.3f, -0.78f, 2.5f, -1.88f)
                verticalLineTo(4.6f)
                curveToRelative(0f, -1.1f, 0.6f, -2.05f, 1.47f, -2.57f)
                close()
                moveTo(1f, 17.9f)
                curveToRelative(0f, -0.5f, 0.4f, -0.9f, 0.9f, -0.9f)
                horizontalLineTo(12f)
                verticalLineToRelative(2.85f)
                curveToRelative(0.02f, 0.8f, 0.3f, 1.55f, 0.75f, 2.15f)
                horizontalLineTo(4f)
                curveToRelative(-1.62f, 0f, -3f, -1.24f, -3f, -2.93f)
                verticalLineTo(17.9f)
                close()
                moveTo(23.25f, 4.37f)
                verticalLineToRelative(2.67f)
                curveToRelative(0f, 0.94f, -0.77f, 1.71f, -1.71f, 1.71f)
                horizontalLineTo(20f)
                verticalLineTo(4.37f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 3.25f, 0f)
                close()
            }
        }.build()
        return _Script24!!
    }

@Suppress("ObjectPropertyName")
private var _Script24: ImageVector? = null
