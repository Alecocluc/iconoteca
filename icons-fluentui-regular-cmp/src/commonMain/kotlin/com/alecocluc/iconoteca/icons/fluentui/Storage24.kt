package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Storage24: ImageVector
    get() {
        if (_Storage24 != null) {
            return _Storage24!!
        }
        _Storage24 = ImageVector.Builder(
            name = "Storage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 2.82f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -2.82f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -2.82f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -3f)
                horizontalLineTo(19f)
                horizontalLineTo(5f)
                close()
                moveToRelative(14f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(14f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(18f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _Storage24!!
    }

@Suppress("ObjectPropertyName")
private var _Storage24: ImageVector? = null
