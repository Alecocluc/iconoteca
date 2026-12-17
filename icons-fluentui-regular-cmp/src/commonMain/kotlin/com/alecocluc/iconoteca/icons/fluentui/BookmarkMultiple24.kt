package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkMultiple24: ImageVector
    get() {
        if (_BookmarkMultiple24 != null) {
            return _BookmarkMultiple24!!
        }
        _BookmarkMultiple24 = ImageVector.Builder(
            name = "BookmarkMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6.75f)
                curveTo(4f, 5.5f, 5f, 4.5f, 6.25f, 4.5f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 0.65f)
                lineToRelative(-5.62f, -3.28f)
                lineToRelative(-5.62f, 3.28f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(6.25f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.2f)
                lineToRelative(4.87f, -2.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, 0f)
                lineTo(16f, 19.94f)
                verticalLineTo(6.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.74f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(9f, -4f)
                arcTo(4.75f, 4.75f, 0f, false, true, 20f, 6.75f)
                verticalLineToRelative(11.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(6.64f)
                reflectiveCurveToRelative(0.11f, -0.56f, 0.8f, -1.08f)
                curveTo(8f, 2f, 8.6f, 2f, 8.6f, 2f)
                horizontalLineToRelative(6.65f)
                close()
            }
        }.build()
        return _BookmarkMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple24: ImageVector? = null
