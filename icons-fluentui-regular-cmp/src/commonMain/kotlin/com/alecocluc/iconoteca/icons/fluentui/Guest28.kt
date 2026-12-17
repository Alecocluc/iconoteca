package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Guest28: ImageVector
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
                moveTo(14f, 8.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
                moveToRelative(-1.75f, 3.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveToRelative(-3.75f, 6.6f)
                curveToRelative(0f, -1.3f, 1.05f, -2.35f, 2.34f, -2.35f)
                horizontalLineToRelative(6.32f)
                curveToRelative(1.3f, 0f, 2.34f, 1.05f, 2.34f, 2.34f)
                curveToRelative(0f, 1.4f, -0.64f, 2.48f, -1.69f, 3.18f)
                arcToRelative(6.87f, 6.87f, 0f, false, true, -3.81f, 0.98f)
                curveToRelative(-1.45f, 0f, -2.8f, -0.3f, -3.81f, -0.98f)
                arcToRelative(3.69f, 3.69f, 0f, false, true, -1.69f, -3.18f)
                close()
                moveToRelative(2.34f, -0.85f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.84f, 0.84f)
                curveToRelative(0f, 0.88f, 0.37f, 1.5f, 1.02f, 1.93f)
                curveToRelative(0.69f, 0.46f, 1.71f, 0.73f, 2.98f, 0.73f)
                arcToRelative(5.4f, 5.4f, 0f, false, false, 2.98f, -0.73f)
                arcTo(2.2f, 2.2f, 0f, false, false, 18f, 18.34f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.84f, -0.84f)
                horizontalLineToRelative(-6.32f)
                close()
                moveTo(12.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(7.5f, -3f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7.75f, 26f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20.25f, 2f)
                close()
                moveTo(6.5f, 4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(7.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.75f)
                close()
            }
        }.build()
        return _Guest28!!
    }

@Suppress("ObjectPropertyName")
private var _Guest28: ImageVector? = null
