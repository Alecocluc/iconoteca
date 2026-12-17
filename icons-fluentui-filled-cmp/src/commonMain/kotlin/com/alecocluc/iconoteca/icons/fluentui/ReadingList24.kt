package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadingList24: ImageVector
    get() {
        if (_ReadingList24 != null) {
            return _ReadingList24!!
        }
        _ReadingList24 = ImageVector.Builder(
            name = "ReadingList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                close()
                moveToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(17f)
                close()
                moveToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                close()
                moveTo(6f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.78f, 1.87f)
                arcToRelative(1f, 1f, 0f, false, true, -1.8f, 0.86f)
                lineToRelative(-0.05f, -0.1f)
                arcTo(1f, 1f, 0f, true, false, 6f, 9f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(14f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                close()
            }
        }.build()
        return _ReadingList24!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingList24: ImageVector? = null
