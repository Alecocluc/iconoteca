package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionHorizontalLeft16: ImageVector
    get() {
        if (_TextDirectionHorizontalLeft16 != null) {
            return _TextDirectionHorizontalLeft16!!
        }
        _TextDirectionHorizontalLeft16 = ImageVector.Builder(
            name = "TextDirectionHorizontalLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.22f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-0.72f, 0.72f)
                horizontalLineToRelative(8.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2f, -2f)
                close()
                moveTo(11f, 2f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.49f)
                lineToRelative(2.25f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.52f)
                lineToRelative(-0.57f, -1.51f)
                horizontalLineToRelative(-1.96f)
                lineToRelative(-0.57f, 1.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.52f)
                lineToRelative(2.25f, -6f)
                lineToRelative(0.05f, -0.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 11f, 2f)
                close()
                moveToRelative(-6.78f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-0.72f, 0.72f)
                horizontalLineToRelative(2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2f, -2f)
                close()
                moveTo(10.58f, 6f)
                horizontalLineToRelative(0.84f)
                lineTo(11f, 4.89f)
                lineTo(10.58f, 6f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalLeft16: ImageVector? = null
