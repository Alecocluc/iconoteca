package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextSortAscending24: ImageVector
    get() {
        if (_TextSortAscending24 != null) {
            return _TextSortAscending24!!
        }
        _TextSortAscending24 = ImageVector.Builder(
            name = "TextSortAscending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 2f)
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
                moveToRelative(-9.48f, 0.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, -0.01f)
                lineToRelative(-3.32f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.54f)
                lineToRelative(0.79f, -2.02f)
                horizontalLineToRelative(3.55f)
                lineToRelative(0.76f, 2.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.52f)
                lineToRelative(-3.18f, -8.5f)
                close()
                moveTo(5.82f, 8f)
                lineToRelative(1.23f, -3.15f)
                lineTo(8.23f, 8f)
                horizontalLineToRelative(-2.4f)
                close()
                moveTo(4f, 13.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.63f, 1.15f)
                lineTo(6.11f, 20.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -1.15f)
                lineToRelative(4.02f, -6.35f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextSortAscending24!!
    }

@Suppress("ObjectPropertyName")
private var _TextSortAscending24: ImageVector? = null
