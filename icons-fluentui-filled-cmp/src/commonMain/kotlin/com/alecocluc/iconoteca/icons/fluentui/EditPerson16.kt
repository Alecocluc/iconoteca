package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditPerson16: ImageVector
    get() {
        if (_EditPerson16 != null) {
            return _EditPerson16!!
        }
        _EditPerson16 = ImageVector.Builder(
            name = "EditPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.53f, 1.76f)
                arcToRelative(2.62f, 2.62f, 0f, true, true, 3.7f, 3.71f)
                lineToRelative(-0.5f, 0.51f)
                arcToRelative(3f, 3f, 0f, false, false, -1.4f, -0.87f)
                lineTo(9.74f, 2.54f)
                lineToRelative(0.78f, -0.78f)
                close()
                moveTo(8.5f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.36f, -2.93f)
                lineTo(9.04f, 3.25f)
                lineTo(2.66f, 9.64f)
                curveToRelative(-0.38f, 0.37f, -0.64f, 0.84f, -0.78f, 1.35f)
                lineToRelative(-0.86f, 3.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.39f, -0.86f)
                curveToRelative(0.51f, -0.14f, 0.98f, -0.4f, 1.35f, -0.78f)
                lineToRelative(0.65f, -0.64f)
                lineToRelative(-0.01f, -0.2f)
                curveToRelative(0f, -1.3f, 1f, -2.38f, 2.27f, -2.49f)
                arcTo(2.99f, 2.99f, 0f, false, true, 8.5f, 8f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(8f, 13.75f, 8f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _EditPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _EditPerson16: ImageVector? = null
