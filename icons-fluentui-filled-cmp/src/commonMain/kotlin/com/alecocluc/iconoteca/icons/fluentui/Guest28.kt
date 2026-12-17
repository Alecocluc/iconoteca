package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guest28: ImageVector
    get() {
        if (_Guest28 != null) {
            return _Guest28!!
        }
        _Guest28 = ImageVector.Builder(
            name = "Guest28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(12f, 5.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(-1.25f, 6f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -6.5f, 0f)
                close()
                moveToRelative(0.1f, 4.25f)
                arcToRelative(2.34f, 2.34f, 0f, false, false, -2.35f, 2.34f)
                curveToRelative(0f, 1.4f, 0.64f, 2.48f, 1.69f, 3.18f)
                curveToRelative(1.01f, 0.68f, 2.36f, 0.98f, 3.81f, 0.98f)
                curveToRelative(1.45f, 0f, 2.8f, -0.3f, 3.81f, -0.98f)
                arcToRelative(3.69f, 3.69f, 0f, false, false, 1.69f, -3.18f)
                curveToRelative(0f, -1.3f, -1.05f, -2.34f, -2.34f, -2.34f)
                horizontalLineToRelative(-6.32f)
                close()
            }
        }.build()
        return _Guest28!!
    }

@Suppress("ObjectPropertyName")
private var _Guest28: ImageVector? = null
