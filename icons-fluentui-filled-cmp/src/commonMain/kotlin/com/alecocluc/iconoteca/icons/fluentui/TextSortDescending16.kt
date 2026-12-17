package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextSortDescending16: ImageVector
    get() {
        if (_TextSortDescending16 != null) {
            return _TextSortDescending16!!
        }
        _TextSortDescending16 = ImageVector.Builder(
            name = "TextSortDescending16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 1.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.6f, 1.21f)
                lineTo(4.27f, 5.5f)
                horizontalLineToRelative(1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.6f, -1.21f)
                lineTo(4.73f, 2.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 1.75f)
                close()
                moveToRelative(3.2f, 6.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-2f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.52f)
                lineTo(3.4f, 14f)
                horizontalLineTo(5.6f)
                lineToRelative(0.19f, 0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, -0.5f)
                lineToRelative(-2f, -5.5f)
                close()
                moveTo(3.94f, 12.5f)
                lineToRelative(0.57f, -1.56f)
                lineToRelative(0.57f, 1.56f)
                horizontalLineTo(3.93f)
                close()
                moveTo(12.25f, 1f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(10.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(1.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextSortDescending16!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortDescending16: ImageVector? = null
