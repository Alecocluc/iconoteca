package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageTable48: ImageVector
    get() {
        if (_ImageTable48 != null) {
            return _ImageTable48!!
        }
        _ImageTable48 = ImageVector.Builder(
            name = "ImageTable48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.5f, 19f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 12f)
                horizontalLineTo(12f)
                verticalLineTo(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8.5f, 12f)
                close()
                moveToRelative(6f, -3.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(19f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-19f)
                close()
                moveToRelative(21.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 36f, 8.5f)
                close()
                moveToRelative(3.5f, 6f)
                horizontalLineTo(36f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-19f)
                close()
                moveToRelative(0f, 21.5f)
                horizontalLineTo(36f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.5f, -3.5f)
                close()
                moveToRelative(-6f, 3.5f)
                verticalLineTo(36f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(19f)
                close()
                moveToRelative(-21.5f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.5f, 3.5f)
                close()
                moveToRelative(-3.5f, -6f)
                horizontalLineTo(12f)
                verticalLineToRelative(-19f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(19f)
                close()
                moveToRelative(6f, -1.55f)
                lineToRelative(6.85f, -6.85f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 5.3f, 0f)
                lineToRelative(6.85f, 6.85f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(17.45f)
                close()
                moveToRelative(17.02f, 1.55f)
                lineToRelative(-6.64f, -6.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-6.64f, 6.63f)
                horizontalLineToRelative(15.04f)
                close()
            }
        }.build()
        return _ImageTable48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable48: ImageVector? = null
