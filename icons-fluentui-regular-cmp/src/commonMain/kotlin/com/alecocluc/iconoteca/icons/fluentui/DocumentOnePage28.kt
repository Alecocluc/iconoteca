package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentOnePage28: ImageVector
    get() {
        if (_DocumentOnePage28 != null) {
            return _DocumentOnePage28!!
        }
        _DocumentOnePage28 = ImageVector.Builder(
            name = "DocumentOnePage28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21.25f, 26f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 2f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(6.75f, 3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6.75f)
                close()
                moveTo(19.25f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.5f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.5f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(10.5f)
                close()
            }
        }.build()
        return _DocumentOnePage28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePage28: ImageVector? = null
