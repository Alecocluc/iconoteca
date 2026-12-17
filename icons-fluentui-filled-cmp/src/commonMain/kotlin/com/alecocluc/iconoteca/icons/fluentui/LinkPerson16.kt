package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkPerson16: ImageVector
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
                moveTo(9.75f, 3f)
                horizontalLineToRelative(0.52f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 3.7f, 4.29f)
                arcToRelative(3f, 3f, 0f, false, false, -1.55f, -1.15f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, -2f, -1.63f)
                lineToRelative(-0.15f, -0.01f)
                horizontalLineToRelative(-0.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(8.9f, 7.5f)
                arcToRelative(3f, 3f, 0f, false, true, 1.76f, -1.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.41f, -0.12f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineTo(8.9f)
                close()
                moveTo(5.75f, 3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.25f, 2.25f, 0f, false, false, 5.6f, 9f)
                horizontalLineToRelative(0.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.2f, -7.5f)
                horizontalLineToRelative(0.2f)
                close()
                moveToRelative(7.75f, 6f)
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
