package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingListAdd16: ImageVector
    get() {
        if (_ReadingListAdd16 != null) {
            return _ReadingListAdd16!!
        }
        _ReadingListAdd16 = ImageVector.Builder(
            name = "ReadingListAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, -0.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.83f, -0.55f)
                arcTo(2f, 2f, 0f, true, false, 4.07f, 6f)
                horizontalLineToRelative(3.27f)
                curveToRelative(0.89f, -0.63f, 1.98f, -1f, 3.15f, -1f)
                horizontalLineTo(4.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, 0f)
                arcTo(1f, 1f, 0f, false, true, 3f, 4f)
                close()
                moveToRelative(0.5f, 3f)
                horizontalLineToRelative(2.76f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                close()
                moveToRelative(-1f, 2f)
                horizontalLineToRelative(2.7f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(1f, 2f)
                horizontalLineToRelative(1.52f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(4f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(7.5f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _ReadingListAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingListAdd16: ImageVector? = null
