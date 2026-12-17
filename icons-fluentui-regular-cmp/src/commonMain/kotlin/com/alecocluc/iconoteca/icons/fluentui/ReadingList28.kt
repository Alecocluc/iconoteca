package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingList28: ImageVector
    get() {
        if (_ReadingList28 != null) {
            return _ReadingList28!!
        }
        _ReadingList28 = ImageVector.Builder(
            name = "ReadingList28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 7.51f)
                arcToRelative(1.98f, 1.98f, 0f, false, true, 3.63f, -1.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.25f, -0.83f)
                arcToRelative(3.48f, 3.48f, 0f, true, false, -2.94f, 5.4f)
                curveToRelative(0.05f, 0.02f, 0.1f, 0.02f, 0.14f, 0.02f)
                horizontalLineToRelative(15.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.14f, -0.01f)
                curveToRelative(-1.1f, 0f, -1.98f, -0.89f, -1.98f, -1.98f)
                close()
                moveTo(11.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13.5f)
                close()
                moveToRelative(-5f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveTo(2f, 17.75f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(4.74f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.74f)
                close()
            }
        }.build()
        return _ReadingList28!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingList28: ImageVector? = null
