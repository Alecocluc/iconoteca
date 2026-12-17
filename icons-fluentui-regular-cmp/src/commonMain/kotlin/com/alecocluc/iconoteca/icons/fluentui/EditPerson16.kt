package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditPerson16: ImageVector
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
                moveTo(14.24f, 1.76f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.71f, 0f)
                lineTo(2.66f, 9.64f)
                curveToRelative(-0.38f, 0.37f, -0.64f, 0.84f, -0.78f, 1.35f)
                lineToRelative(-0.86f, 3.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.39f, -0.86f)
                curveToRelative(0.51f, -0.14f, 0.98f, -0.4f, 1.35f, -0.78f)
                lineToRelative(0.64f, -0.63f)
                verticalLineToRelative(-0.39f)
                curveToRelative(0f, -0.63f, 0.23f, -1.2f, 0.61f, -1.64f)
                lineToRelative(-1.95f, 1.96f)
                curveToRelative(-0.25f, 0.24f, -0.56f, 0.42f, -0.9f, 0.5f)
                lineToRelative(-2.57f, 0.67f)
                lineToRelative(0.66f, -2.57f)
                curveToRelative(0.09f, -0.34f, 0.27f, -0.65f, 0.51f, -0.9f)
                lineToRelative(6.39f, -6.38f)
                lineToRelative(1.11f, 1.1f)
                arcToRelative(3.01f, 3.01f, 0f, false, true, 1.46f, 0.05f)
                lineToRelative(-1.86f, -1.86f)
                lineToRelative(0.78f, -0.78f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.29f, 2.3f)
                lineToRelative(-0.6f, 0.6f)
                curveToRelative(0.3f, 0.15f, 0.57f, 0.37f, 0.8f, 0.61f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.72f)
                close()
                moveTo(13.5f, 8f)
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
