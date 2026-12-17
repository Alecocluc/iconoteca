package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageTable48: ImageVector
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
                moveTo(12f, 6f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6f, 6f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-6f, 8.5f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-19f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.5f, -2.5f)
                horizontalLineToRelative(19f)
                verticalLineTo(6f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(6f)
                close()
                moveTo(36f, 6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(6f, 8.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-19f)
                close()
                moveTo(42f, 36f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 6f, -6f)
                close()
                moveToRelative(-8.5f, 6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(19f)
                close()
                moveTo(12f, 42f)
                verticalLineToRelative(-6f)
                horizontalLineTo(6f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 6f, 6f)
                close()
                moveToRelative(2.5f, -10.05f)
                lineToRelative(6.85f, -6.85f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 5.3f, 0f)
                lineToRelative(6.85f, 6.85f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(17.45f)
                close()
                moveTo(26.5f, 19f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(5.02f, 14.5f)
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
