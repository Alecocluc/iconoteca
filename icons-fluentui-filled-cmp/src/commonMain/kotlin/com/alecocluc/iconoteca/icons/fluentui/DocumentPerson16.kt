package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPerson16: ImageVector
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
                moveTo(8f, 1f)
                verticalLineToRelative(3.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(7.81f)
                lineToRelative(0.02f, -0.02f)
                arcTo(3.2f, 3.2f, 0f, false, false, 9f, 12.5f)
                curveToRelative(0f, -1.3f, -1f, -2.38f, -2.27f, -2.49f)
                arcTo(3f, 3f, 0f, false, false, 3f, 5.41f)
                verticalLineTo(2.5f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(9f, 1.25f)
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
