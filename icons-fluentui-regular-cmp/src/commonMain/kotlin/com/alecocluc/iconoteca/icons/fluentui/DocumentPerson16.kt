package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPerson16: ImageVector
    get() {
        if (_DocumentPerson16 != null) {
            return _DocumentPerson16!!
        }
        _DocumentPerson16 = ImageVector.Builder(
            name = "DocumentPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.4f)
                curveToRelative(0.3f, -0.17f, 0.64f, -0.3f, 1f, -0.36f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8.63f)
                curveToRelative(-0.19f, 0.36f, -0.45f, 0.7f, -0.8f, 0.98f)
                lineTo(7.8f, 15f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineTo(9.65f, 1.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.59f, 1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.8f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.2f)
                lineTo(11.8f, 5f)
                close()
                moveTo(6.5f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(8f, 12.5f)
                curveTo(8f, 13.75f, 7f, 15f, 4.5f, 15f)
                reflectiveCurveTo(1f, 13.75f, 1f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _DocumentPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPerson16: ImageVector? = null
