package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadingListAdd28: ImageVector
    get() {
        if (_ReadingListAdd28 != null) {
            return _ReadingListAdd28!!
        }
        _ReadingListAdd28 = ImageVector.Builder(
            name = "ReadingListAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.75f, -0.83f)
                arcTo(1f, 1f, 0f, false, false, 8.4f, 5.56f)
                arcTo(3.5f, 3.5f, 0f, true, false, 5.46f, 11f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 7.5f)
                close()
                moveTo(12f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(12f)
                close()
                moveToRelative(-5f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8.4f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 5.06f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-4f, 4f)
                horizontalLineToRelative(10.87f)
                curveToRelative(-0.33f, 0.62f, -0.58f, 1.3f, -0.72f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(4f, 4f)
                horizontalLineToRelative(6.02f)
                curveToRelative(0.04f, 0.7f, 0.18f, 1.37f, 0.4f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(20f, -0.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _ReadingListAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingListAdd28: ImageVector? = null
