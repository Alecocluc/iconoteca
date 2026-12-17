package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.History28: ImageVector
    get() {
        if (_History28 != null) {
            return _History28!!
        }
        _History28 = ImageVector.Builder(
            name = "History28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                arcToRelative(9.5f, 9.5f, 0f, true, true, -9.43f, 8.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, -0.18f)
                arcToRelative(11f, 11f, 0f, true, false, 3.42f, -6.7f)
                verticalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(7.07f)
                curveToRelative(1.74f, -1.85f, 4.2f, -3f, 6.93f, -3f)
                close()
                moveToRelative(0.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.5f)
                verticalLineTo(7.75f)
                close()
            }
        }.build()
        return _History28!!
    }

@Suppress("ObjectPropertyName")
private var _History28: ImageVector? = null
