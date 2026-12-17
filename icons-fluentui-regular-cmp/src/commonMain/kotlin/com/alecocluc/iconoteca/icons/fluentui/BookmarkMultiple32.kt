package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkMultiple32: ImageVector
    get() {
        if (_BookmarkMultiple32 != null) {
            return _BookmarkMultiple32!!
        }
        _BookmarkMultiple32 = ImageVector.Builder(
            name = "BookmarkMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 4f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, 3.23f, -2f)
                horizontalLineToRelative(6.97f)
                arcTo(7.5f, 7.5f, 0f, false, true, 27f, 9.5f)
                verticalLineToRelative(13.43f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -2f, 3.23f)
                verticalLineTo(9.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 19.5f, 4f)
                horizontalLineTo(9.3f)
                close()
                moveToRelative(-0.55f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 9.75f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.6f, 0.8f)
                lineToRelative(6.94f, -5.09f)
                lineToRelative(7.92f, 5.13f)
                arcTo(1f, 1f, 0f, false, false, 23f, 29f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 6f)
                horizontalLineTo(8.75f)
                close()
                moveTo(7f, 9.75f)
                curveTo(7f, 8.78f, 7.78f, 8f, 8.75f, 8f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(17.41f)
                lineToRelative(-6.96f, -4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.13f, 0.03f)
                lineTo(7f, 27.03f)
                verticalLineTo(9.75f)
                close()
            }
        }.build()
        return _BookmarkMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple32: ImageVector? = null
