package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkPerson20: ImageVector
    get() {
        if (_LinkPerson20 != null) {
            return _LinkPerson20!!
        }
        _LinkPerson20 = ImageVector.Builder(
            name = "LinkPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 4f)
                horizontalLineTo(5.78f)
                arcTo(4f, 4f, 0f, false, false, 6f, 12f)
                horizontalLineToRelative(2.09f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 11f)
                horizontalLineTo(5.8f)
                arcTo(3f, 3f, 0f, false, true, 6f, 5f)
                horizontalLineToRelative(2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.41f, -0.5f)
                close()
                moveTo(18f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-2.09f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12f, 5f)
                horizontalLineToRelative(2.2f)
                arcToRelative(3f, 3f, 0f, false, true, 2.26f, 4.72f)
                curveToRelative(0.26f, 0.23f, 0.48f, 0.5f, 0.65f, 0.8f)
                curveToRelative(0.56f, -0.69f, 0.89f, -1.57f, 0.89f, -2.52f)
                close()
                moveToRelative(-4f, -0.5f)
                horizontalLineTo(5.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(8.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                close()
                moveToRelative(2.5f, 4.5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(11f, 17.75f, 11f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _LinkPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkPerson20: ImageVector? = null
