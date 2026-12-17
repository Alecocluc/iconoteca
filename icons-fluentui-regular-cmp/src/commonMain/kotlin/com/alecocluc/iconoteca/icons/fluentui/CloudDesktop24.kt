package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudDesktop24: ImageVector
    get() {
        if (_CloudDesktop24 != null) {
            return _CloudDesktop24!!
        }
        _CloudDesktop24 = ImageVector.Builder(
            name = "CloudDesktop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.82f)
                verticalLineToRelative(0.05f)
                curveToRelative(0f, 0.28f, -0.35f, 0.63f, -0.63f, 0.63f)
                horizontalLineToRelative(-3.75f)
                curveToRelative(-0.27f, 0f, -0.62f, -0.35f, -0.62f, -0.63f)
                verticalLineTo(22.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                close()
                moveTo(12f, 4f)
                arcToRelative(6f, 6f, 0f, false, true, 5.92f, 5.02f)
                arcTo(4.5f, 4.5f, 0f, false, true, 21.74f, 12f)
                horizontalLineTo(20.1f)
                arcToRelative(3f, 3f, 0f, false, false, -2.59f, -1.5f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.71f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineTo(11f)
                verticalLineTo(18f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcTo(6f, 6f, 0f, false, true, 12f, 4f)
                close()
            }
        }.build()
        return _CloudDesktop24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDesktop24: ImageVector? = null
