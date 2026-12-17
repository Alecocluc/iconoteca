package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Script24: ImageVector
    get() {
        if (_Script24 != null) {
            return _Script24!!
        }
        _Script24 = ImageVector.Builder(
            name = "Script24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.8f, 2f)
                horizontalLineTo(7.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 5.25f)
                verticalLineTo(15.5f)
                horizontalLineTo(2.75f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(1.82f)
                arcTo(2.94f, 2.94f, 0f, false, false, 4f, 22f)
                horizontalLineToRelative(11.25f)
                arcToRelative(3.22f, 3.22f, 0f, false, false, 3.28f, -3.11f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(3.27f)
                curveToRelative(0.66f, 0f, 1.2f, -0.54f, 1.2f, -1.2f)
                verticalLineTo(4.98f)
                arcToRelative(2.98f, 2.98f, 0f, false, false, -3.2f, -2.97f)
                close()
                moveTo(7.75f, 3.5f)
                horizontalLineToRelative(9.68f)
                curveToRelative(-0.25f, 0.44f, -0.4f, 0.94f, -0.4f, 1.48f)
                verticalLineToRelative(13.87f)
                curveToRelative(0f, 0.88f, -0.76f, 1.65f, -1.78f, 1.65f)
                curveToRelative(-1.01f, 0f, -1.77f, -0.77f, -1.77f, -1.65f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(-5f, 13.5f)
                horizontalLineToRelative(9.23f)
                verticalLineToRelative(1.85f)
                curveToRelative(0f, 0.61f, 0.17f, 1.17f, 0.48f, 1.65f)
                horizontalLineTo(4f)
                curveToRelative(-0.86f, 0f, -1.5f, -0.63f, -1.5f, -1.43f)
                verticalLineToRelative(-1.82f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                close()
                moveTo(21.5f, 4.98f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.97f)
                verticalLineTo(4.98f)
                arcToRelative(1.48f, 1.48f, 0f, true, true, 2.97f, 0f)
                close()
            }
        }.build()
        return _Script24!!
    }

@Suppress("ObjectPropertyName")
private var _Script24: ImageVector? = null
