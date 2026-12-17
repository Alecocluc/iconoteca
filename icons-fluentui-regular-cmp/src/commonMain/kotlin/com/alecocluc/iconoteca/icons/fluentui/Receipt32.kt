package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Receipt32: ImageVector
    get() {
        if (_Receipt32 != null) {
            return _Receipt32!!
        }
        _Receipt32 = ImageVector.Builder(
            name = "Receipt32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveTo(21.55f, 3f, 23f, 4.46f, 23f, 6.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(6.25f)
                close()
                moveTo(23f, 27f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(6f)
                close()
                moveTo(6.25f, 5f)
                curveTo(5.56f, 5f, 5f, 5.56f, 5f, 6.25f)
                verticalLineTo(24.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(21f)
                verticalLineTo(6.25f)
                curveTo(21f, 5.56f, 20.44f, 5f, 19.75f, 5f)
                horizontalLineTo(6.25f)
                close()
                moveTo(9f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Receipt32!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt32: ImageVector? = null
