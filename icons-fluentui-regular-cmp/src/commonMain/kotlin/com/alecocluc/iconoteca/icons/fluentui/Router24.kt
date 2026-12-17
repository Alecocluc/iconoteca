package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Router24: ImageVector
    get() {
        if (_Router24 != null) {
            return _Router24!!
        }
        _Router24 = ImageVector.Builder(
            name = "Router24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcTo(7.5f, 7.5f, 0f, false, false, 4.5f, 11f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11f)
                arcToRelative(9f, 9f, 0f, false, true, 18f, 0f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11f)
                arcTo(7.5f, 7.5f, 0f, false, false, 12f, 3.5f)
                close()
                moveToRelative(0f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 11f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 6.5f)
                close()
                moveTo(12f, 8f)
                arcToRelative(3f, 3f, 0f, false, false, -0.75f, 5.9f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineToRelative(-5.25f)
                verticalLineToRelative(-2.1f)
                arcTo(3f, 3f, 0f, false, false, 12f, 8f)
                close()
                moveToRelative(-1.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(6f, 17.5f)
                horizontalLineToRelative(12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Router24!!
    }

@Suppress("ObjectPropertyName")
private var _Router24: ImageVector? = null
