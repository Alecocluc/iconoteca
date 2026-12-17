package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkMultiple28: ImageVector
    get() {
        if (_BookmarkMultiple28 != null) {
            return _BookmarkMultiple28!!
        }
        _BookmarkMultiple28 = ImageVector.Builder(
            name = "BookmarkMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.4f, 3.5f)
                arcTo(3f, 3f, 0f, false, true, 11f, 2f)
                horizontalLineToRelative(6.25f)
                arcTo(5.75f, 5.75f, 0f, false, true, 23f, 7.75f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, -1.5f, 2.6f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -2.35f, -1.9f, -4.25f, -4.25f, -4.25f)
                horizontalLineTo(8.4f)
                close()
                moveTo(8f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(17.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, 0.62f)
                lineToRelative(6.33f, -4.22f)
                lineToRelative(6.33f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, -0.62f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(8f)
                close()
                moveTo(6.5f, 8f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(15.85f)
                lineToRelative(-5.58f, -3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.84f, 0f)
                lineTo(6.5f, 23.85f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _BookmarkMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple28: ImageVector? = null
