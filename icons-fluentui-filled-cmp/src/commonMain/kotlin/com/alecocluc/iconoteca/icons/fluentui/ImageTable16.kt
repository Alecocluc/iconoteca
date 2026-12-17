package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageTable16: ImageVector
    get() {
        if (_ImageTable16 != null) {
            return _ImageTable16!!
        }
        _ImageTable16 = ImageVector.Builder(
            name = "ImageTable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2.05f, 4f)
                horizontalLineTo(4f)
                verticalLineTo(2.05f)
                close()
                moveTo(2f, 5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                close()
                moveToRelative(3f, -1f)
                horizontalLineToRelative(6f)
                verticalLineTo(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(7f, -1.95f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.95f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 2.05f)
                close()
                moveTo(14f, 5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                close()
                moveToRelative(-0.05f, 7f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.95f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.95f, 12f)
                close()
                moveTo(11f, 14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-7f, -0.05f)
                verticalLineTo(12f)
                horizontalLineTo(2.05f)
                curveToRelative(0.2f, 0.98f, 0.97f, 1.75f, 1.95f, 1.95f)
                close()
                moveTo(5f, 5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.3f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(0.3f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1.29f, 4f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.98f, 0f)
                lineToRelative(-0.8f, 0.8f)
                horizontalLineToRelative(2.58f)
                close()
            }
        }.build()
        return _ImageTable16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable16: ImageVector? = null
