package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionVertical20: ImageVector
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
                moveTo(5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(10.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(8f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0f, -1.07f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.28f, 1.06f, 0.01f)
                lineToRelative(0.72f, 0.72f)
                verticalLineToRelative(-1.69f)
                close()
                moveTo(13.5f, 3f)
                curveToRelative(0.3f, 0f, 0.58f, 0.19f, 0.7f, 0.47f)
                lineToRelative(3f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineTo(15f, 9.5f)
                horizontalLineToRelative(-3f)
                lineToRelative(-0.8f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.56f)
                lineToRelative(3f, -7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.7f, -0.47f)
                close()
                moveToRelative(0f, 2.77f)
                lineTo(12.6f, 8f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-0.9f, -2.23f)
                close()
            }
        }.build()
        return _TextDirectionVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionVertical20: ImageVector? = null
