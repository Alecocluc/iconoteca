package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSortDescending24: ImageVector
    get() {
        if (_TextSortDescending24 != null) {
            return _TextSortDescending24!!
        }
        _TextSortDescending24 = ImageVector.Builder(
            name = "TextSortDescending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.63f, 1.15f)
                lineTo(6.11f, 9.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -1.15f)
                lineTo(8.14f, 3.5f)
                horizontalLineTo(4.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4f, 2.75f)
                close()
                moveToRelative(2.37f, 9.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.4f, 0f)
                lineToRelative(3.18f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.53f)
                lineToRelative(-0.76f, -2.01f)
                horizontalLineTo(5.24f)
                lineToRelative(-0.8f, 2.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.39f, -0.54f)
                lineToRelative(3.32f, -8.5f)
                close()
                moveTo(8.23f, 18f)
                lineToRelative(-1.18f, -3.15f)
                lineTo(5.82f, 18f)
                horizontalLineToRelative(2.41f)
                close()
                moveToRelative(9.02f, -16f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(16.69f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-3.5f, 3.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.22f, 2.22f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextSortDescending24!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortDescending24: ImageVector? = null
