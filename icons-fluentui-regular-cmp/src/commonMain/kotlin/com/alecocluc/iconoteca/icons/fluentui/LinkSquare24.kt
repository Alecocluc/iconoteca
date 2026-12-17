package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkSquare24: ImageVector
    get() {
        if (_LinkSquare24 != null) {
            return _LinkSquare24!!
        }
        _LinkSquare24 = ImageVector.Builder(
            name = "LinkSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineTo(7.5f)
                verticalLineTo(14f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(10f, 11.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(13f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, 3.25f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(6f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(16.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _LinkSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSquare24: ImageVector? = null
