package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMinimize28: ImageVector
    get() {
        if (_ArrowMinimize28 != null) {
            return _ArrowMinimize28!!
        }
        _ArrowMinimize28 = ImageVector.Builder(
            name = "ArrowMinimize28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 15f)
                horizontalLineToRelative(8f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-6.29f)
                lineToRelative(-7.97f, 7.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(7.97f, -7.97f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(25.53f, 2.47f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-7.97f, 7.97f)
                horizontalLineToRelative(6.19f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(6.29f)
                lineToRelative(7.97f, -7.97f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ArrowMinimize28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimize28: ImageVector? = null
