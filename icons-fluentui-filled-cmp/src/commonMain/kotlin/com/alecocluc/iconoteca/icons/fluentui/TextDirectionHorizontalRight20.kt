package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionHorizontalRight20: ImageVector
    get() {
        if (_TextDirectionHorizontalRight20 != null) {
            return _TextDirectionHorizontalRight20!!
        }
        _TextDirectionHorizontalRight20 = ImageVector.Builder(
            name = "TextDirectionHorizontalRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                curveToRelative(0.3f, 0f, 0.58f, 0.19f, 0.7f, 0.47f)
                lineToRelative(3f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineTo(8f, 9.5f)
                horizontalLineTo(5f)
                lineToRelative(-0.8f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.56f)
                lineToRelative(3f, -7.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6.5f, 3f)
                close()
                moveToRelative(0f, 2.77f)
                lineTo(5.6f, 8f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-0.9f, -2.23f)
                close()
                moveToRelative(8.28f, -1.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                horizontalLineToRelative(-3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.69f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(0f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.69f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalRight20: ImageVector? = null
