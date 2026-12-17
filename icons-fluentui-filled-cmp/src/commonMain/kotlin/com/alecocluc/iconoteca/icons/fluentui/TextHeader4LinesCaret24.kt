package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader4LinesCaret24: ImageVector
    get() {
        if (_TextHeader4LinesCaret24 != null) {
            return _TextHeader4LinesCaret24!!
        }
        _TextHeader4LinesCaret24 = ImageVector.Builder(
            name = "TextHeader4LinesCaret24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
                moveTo(3f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(7.5f)
                horizontalLineTo(4f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(11.22f, 0.38f)
                arcTo(1f, 1f, 0f, false, true, 16f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.78f, -1.63f)
                lineToRelative(4f, -5f)
                close()
                moveTo(21.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, 1.28f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 18.25f, 5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-8.17f, 2f)
                horizontalLineTo(14f)
                verticalLineTo(5.85f)
                lineTo(13.08f, 7f)
                close()
            }
        }.build()
        return _TextHeader4LinesCaret24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader4LinesCaret24: ImageVector? = null
