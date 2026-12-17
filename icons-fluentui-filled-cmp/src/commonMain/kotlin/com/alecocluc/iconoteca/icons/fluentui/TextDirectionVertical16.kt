package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionVertical16: ImageVector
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
                moveTo(4.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(6.5f, 7.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.19f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineToRelative(-1.19f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, -7.5f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.49f)
                lineToRelative(2.25f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.52f)
                lineToRelative(-0.57f, -1.51f)
                horizontalLineToRelative(-1.96f)
                lineTo(9.7f, 9.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.52f)
                lineToRelative(2.25f, -6f)
                lineToRelative(0.05f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.65f, -0.39f)
                close()
                moveToRelative(-0.42f, 4f)
                horizontalLineToRelative(0.84f)
                lineToRelative(-0.42f, -1.11f)
                lineTo(10.83f, 6f)
                close()
            }
        }.build()
        return _TextDirectionVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionVertical16: ImageVector? = null
