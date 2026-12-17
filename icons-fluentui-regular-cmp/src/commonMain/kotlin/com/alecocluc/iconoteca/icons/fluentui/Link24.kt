package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Link24: ImageVector
    get() {
        if (_Link24 != null) {
            return _Link24!!
        }
        _Link24 = ImageVector.Builder(
            name = "Link24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.11f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.2f, 7f)
                horizontalLineToRelative(2.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.11f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -0.25f, -10f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(17f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 0.25f, 10f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.11f, -1.5f)
                horizontalLineTo(17f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.2f, -7f)
                horizontalLineToRelative(-2.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.11f, -1.5f)
                horizontalLineTo(17f)
                close()
                moveTo(7f, 11.25f)
                horizontalLineToRelative(10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(17f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Link24!!
    }

@Suppress("ObjectPropertyName")
private var _Link24: ImageVector? = null
