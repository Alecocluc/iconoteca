package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionHorizontalLeft20: ImageVector
    get() {
        if (_TextDirectionHorizontalLeft20 != null) {
            return _TextDirectionHorizontalLeft20!!
        }
        _TextDirectionHorizontalLeft20 = ImageVector.Builder(
            name = "TextDirectionHorizontalLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.19f, -0.7f, 0.47f)
                lineToRelative(-3f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.56f)
                lineTo(12f, 9.5f)
                horizontalLineToRelative(3f)
                lineToRelative(0.8f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.56f)
                lineToRelative(-3f, -7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.7f, -0.47f)
                close()
                moveToRelative(0f, 2.77f)
                lineTo(14.4f, 8f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(0.9f, -2.23f)
                close()
                moveTo(5.22f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineTo(5.56f, 6f)
                horizontalLineToRelative(3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(0f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-0.72f, 0.72f)
                horizontalLineToRelative(10.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalLeft20: ImageVector? = null
