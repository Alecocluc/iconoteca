package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader4LinesCaret24: ImageVector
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
                moveTo(21.25f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(18.5f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(18.5f)
                close()
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(11.4f, 0.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.35f, 0.45f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.6f, -1.2f)
                lineToRelative(4f, -5.5f)
                close()
                moveToRelative(7.1f, 2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, 1.28f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 18.25f, 5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-9.03f, 2.5f)
                horizontalLineTo(14f)
                verticalLineTo(5.06f)
                lineTo(12.22f, 7.5f)
                close()
            }
        }.build()
        return _TextHeader4LinesCaret24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader4LinesCaret24: ImageVector? = null
