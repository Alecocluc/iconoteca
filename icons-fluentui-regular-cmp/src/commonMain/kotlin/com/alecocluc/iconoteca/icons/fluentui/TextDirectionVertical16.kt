package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionVertical16: ImageVector
    get() {
        if (_TextDirectionVertical16 != null) {
            return _TextDirectionVertical16!!
        }
        _TextDirectionVertical16 = ImageVector.Builder(
            name = "TextDirectionVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(9.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(4f, 12.29f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6f, 7.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.3f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 12.29f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0f, -7.5f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(2.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.36f)
                lineTo(11.7f, 7f)
                horizontalLineTo(9.3f)
                lineToRelative(-0.83f, 2.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(2.5f, -6.5f)
                lineToRelative(0.04f, -0.07f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10.5f, 2f)
                close()
                moveToRelative(-0.81f, 4f)
                horizontalLineToRelative(1.62f)
                lineToRelative(-0.81f, -2.1f)
                lineTo(9.69f, 6f)
                close()
            }
        }.build()
        return _TextDirectionVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionVertical16: ImageVector? = null
