package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionHorizontalRight16: ImageVector
    get() {
        if (_TextDirectionHorizontalRight16 != null) {
            return _TextDirectionHorizontalRight16!!
        }
        _TextDirectionHorizontalRight16 = ImageVector.Builder(
            name = "TextDirectionHorizontalRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.72f, 9.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.69f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(5f, 2f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.49f)
                lineToRelative(2.25f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.52f)
                lineTo(5.98f, 7.5f)
                horizontalLineTo(4.02f)
                lineToRelative(-0.57f, 1.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.52f)
                lineToRelative(2.25f, -6f)
                lineToRelative(0.05f, -0.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 2f)
                close()
                moveToRelative(5.72f, 0.72f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(4.58f, 6f)
                horizontalLineToRelative(0.84f)
                lineTo(5f, 4.89f)
                lineTo(4.58f, 6f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalRight16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalRight16: ImageVector? = null
