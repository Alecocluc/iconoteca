package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBold16: ImageVector
    get() {
        if (_TextBold16 != null) {
            return _TextBold16!!
        }
        _TextBold16 = ImageVector.Builder(
            name = "TextBold16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3.3f)
                curveTo(4f, 2.6f, 4.6f, 2f, 5.3f, 2f)
                horizontalLineToRelative(3.3f)
                curveToRelative(2f, 0f, 3.5f, 1.7f, 3.5f, 3.5f)
                curveToRelative(0f, 0.7f, -0.2f, 1.4f, -0.6f, 1.9f)
                curveToRelative(0.7f, 0.6f, 1.2f, 1.6f, 1.2f, 2.8f)
                curveToRelative(0f, 2.4f, -2f, 3.7f, -3.7f, 3.7f)
                horizontalLineTo(5.3f)
                curveToRelative(-0.7f, 0.1f, -1.3f, -0.5f, -1.3f, -1.2f)
                verticalLineTo(3.3f)
                close()
                moveToRelative(2.6f, 1.3f)
                verticalLineToRelative(1.9f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(0.1f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineToRelative(2.4f)
                horizontalLineTo(9f)
                curveToRelative(0.6f, 0f, 1.2f, -0.5f, 1.2f, -1.2f)
                reflectiveCurveTo(9.6f, 9.1f, 9f, 9.1f)
                horizontalLineTo(6.6f)
                close()
            }
        }.build()
        return _TextBold16!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold16: ImageVector? = null
