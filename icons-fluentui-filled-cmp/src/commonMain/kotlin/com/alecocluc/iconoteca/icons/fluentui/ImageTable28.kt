package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageTable28: ImageVector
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
                moveTo(6.5f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.5f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(5f, -1.5f)
                horizontalLineToRelative(12f)
                verticalLineTo(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3.5f)
                close()
                moveTo(21.5f, 3f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.5f, 3f)
                close()
                moveTo(25f, 8f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(12f)
                horizontalLineTo(25f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 13.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.5f, -3.5f)
                close()
                moveTo(20f, 25f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(8f)
                verticalLineTo(25f)
                horizontalLineToRelative(12f)
                close()
                moveTo(6.5f, 25f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.5f, 25f)
                close()
                moveTo(8f, 19.16f)
                lineToRelative(4.59f, -4.58f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineTo(20f, 19.17f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(11.17f)
                close()
                moveTo(15.5f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(3.2f, 9f)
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
