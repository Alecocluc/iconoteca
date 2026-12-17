package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionVertical20: ImageVector
    get() {
        if (_TextDirectionVertical20 != null) {
            return _TextDirectionVertical20!!
        }
        _TextDirectionVertical20 = ImageVector.Builder(
            name = "TextDirectionVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(11.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(5f, 15.29f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(8f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(13f, 15.29f)
                verticalLineTo(12.5f)
                close()
                moveToRelative(0.5f, -9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.32f)
                lineToRelative(-3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.36f)
                lineToRelative(1f, -2.68f)
                horizontalLineToRelative(3.06f)
                lineToRelative(1f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, -0.36f)
                lineToRelative(-3f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13.5f, 3f)
                close()
                moveToRelative(0f, 1.92f)
                lineTo(14.65f, 8f)
                horizontalLineToRelative(-2.3f)
                lineToRelative(1.15f, -3.08f)
                close()
            }
        }.build()
        return _TextDirectionVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionVertical20: ImageVector? = null
