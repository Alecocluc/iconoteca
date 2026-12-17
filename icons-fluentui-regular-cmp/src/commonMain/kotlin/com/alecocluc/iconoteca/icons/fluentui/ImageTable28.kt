package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageTable28: ImageVector
    get() {
        if (_ImageTable28 != null) {
            return _ImageTable28!!
        }
        _ImageTable28 = ImageVector.Builder(
            name = "ImageTable28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(1.51f, -0.25f)
                horizontalLineTo(6.5f)
                verticalLineTo(4.51f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.51f, 6.5f)
                close()
                moveTo(8f, 4.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(13.5f, 0.01f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(1.99f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.99f, -1.99f)
                close()
                moveToRelative(2f, 3.49f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                close()
                moveToRelative(-0.01f, 13.5f)
                horizontalLineTo(21.5f)
                verticalLineToRelative(1.99f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.99f, -1.99f)
                close()
                moveToRelative(-3.49f, 2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-13.5f, -0.01f)
                verticalLineTo(21.5f)
                horizontalLineTo(4.51f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.99f, 1.99f)
                close()
                moveTo(4.5f, 20f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(3.5f, -0.83f)
                lineToRelative(4.59f, -4.58f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineTo(20f, 19.17f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(11.17f)
                close()
                moveToRelative(10.7f, 0.83f)
                lineToRelative(-4.35f, -4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9.29f, 20f)
                horizontalLineToRelative(9.42f)
                close()
            }
        }.build()
        return _ImageTable28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable28: ImageVector? = null
