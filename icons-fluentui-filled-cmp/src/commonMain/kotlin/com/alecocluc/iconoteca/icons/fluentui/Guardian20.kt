package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guardian20: ImageVector
    get() {
        if (_Guardian20 != null) {
            return _Guardian20!!
        }
        _Guardian20 = ImageVector.Builder(
            name = "Guardian20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(10.73f, 9f)
                arcTo(2f, 2f, 0f, false, false, 9f, 8f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(12.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, -0.27f, -1f)
                close()
                moveTo(14f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-3f, 6.23f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, -1.73f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, -0.17f, -1f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(3.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-2.52f)
                close()
            }
        }.build()
        return _Guardian20!!
    }

@Suppress("ObjectPropertyName")
private var _Guardian20: ImageVector? = null
