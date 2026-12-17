package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.XboxOneConsole20: ImageVector
    get() {
        if (_XboxOneConsole20 != null) {
            return _XboxOneConsole20!!
        }
        _XboxOneConsole20 = ImageVector.Builder(
            name = "XboxOneConsole20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                close()
                moveTo(5f, 13f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-2f, -2f)
                horizontalLineToRelative(14f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(12.25f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _XboxOneConsole20!!
    }

@Suppress("ObjectPropertyName")
private var _XboxOneConsole20: ImageVector? = null
