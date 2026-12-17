package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProjectionScreenDismiss28: ImageVector
    get() {
        if (_ProjectionScreenDismiss28 != null) {
            return _ProjectionScreenDismiss28!!
        }
        _ProjectionScreenDismiss28 = ImageVector.Builder(
            name = "ProjectionScreenDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(21.21f, 7.5f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(20.5f, 6.79f)
                lineToRelative(-2.65f, -2.64f)
                close()
                moveTo(20.5f, 15f)
                curveToRelative(1.69f, 0f, 3.25f, -0.56f, 4.5f, -1.5f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3f, 16.25f)
                verticalLineTo(6.73f)
                arcTo(2f, 2f, 0f, false, true, 4f, 3f)
                horizontalLineToRelative(10.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 6f, 12f)
                close()
            }
        }.build()
        return _ProjectionScreenDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectionScreenDismiss28: ImageVector? = null
