package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPageNumber20: ImageVector
    get() {
        if (_DocumentPageNumber20 != null) {
            return _DocumentPageNumber20!!
        }
        _DocumentPageNumber20 = ImageVector.Builder(
            name = "DocumentPageNumber20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.75f, 9.5f)
                lineToRelative(-0.22f, 1.5f)
                horizontalLineTo(9.3f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineToRelative(1.24f)
                close()
                moveTo(5.5f, 2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(2.57f, 10.44f)
                lineToRelative(0.07f, -0.44f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(0.78f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.65f)
                lineToRelative(0.16f, -1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.14f)
                lineToRelative(-0.14f, 0.93f)
                horizontalLineToRelative(1.24f)
                lineToRelative(0.16f, -1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.14f)
                lineToRelative(-0.14f, 0.93f)
                horizontalLineToRelative(0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.74f)
                lineToRelative(-0.22f, 1.5f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.6f)
                lineToRelative(-0.09f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.99f, -0.15f)
                lineToRelative(0.07f, -0.44f)
                horizontalLineTo(9.15f)
                lineToRelative(-0.09f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.99f, -0.15f)
                close()
            }
        }.build()
        return _DocumentPageNumber20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPageNumber20: ImageVector? = null
