package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkPerson16: ImageVector
    get() {
        if (_LinkPerson16 != null) {
            return _LinkPerson16!!
        }
        _LinkPerson16 = ImageVector.Builder(
            name = "LinkPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                horizontalLineToRelative(1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.42f, 4.23f)
                arcTo(3.02f, 3.02f, 0f, false, false, 13f, 6.4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.66f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(0.09f)
                close()
                moveToRelative(-0.24f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 1.52f, -0.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, -0.09f)
                horizontalLineTo(5.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(3.76f)
                close()
                moveTo(5.5f, 3f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.16f, 5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.2f, -7f)
                horizontalLineToRelative(0.2f)
                close()
                moveToRelative(8f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(8f, 14.75f, 8f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _LinkPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkPerson16: ImageVector? = null
