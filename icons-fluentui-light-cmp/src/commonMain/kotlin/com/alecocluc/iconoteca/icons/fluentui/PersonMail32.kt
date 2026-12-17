package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PersonMail32: ImageVector
    get() {
        if (_PersonMail32 != null) {
            return _PersonMail32!!
        }
        _PersonMail32 = ImageVector.Builder(
            name = "PersonMail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveTo(8f, 9f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 8f, 9f)
                close()
                moveToRelative(-2.5f, 9f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 21.5f)
                verticalLineToRelative(0.67f)
                curveTo(2f, 24.3f, 4.76f, 29.99f, 13.97f, 30f)
                arcToRelative(4.47f, 4.47f, 0f, false, true, -0.36f, -1f)
                curveTo(5.17f, 28.84f, 3f, 23.66f, 3f, 22.17f)
                verticalLineToRelative(-0.67f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 19f)
                horizontalLineToRelative(8.11f)
                curveToRelative(0.08f, -0.35f, 0.2f, -0.69f, 0.36f, -1f)
                horizontalLineTo(5.5f)
                close()
                moveTo(18f, 17f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.2f)
                lineToRelative(8f, 4.44f)
                lineToRelative(8f, -4.44f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(18f)
                close()
                moveToRelative(13f, 4.91f)
                lineToRelative(-7.64f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, 0f)
                lineTo(15f, 21.9f)
                verticalLineTo(28f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-6.09f)
                close()
            }
        }.build()
        return _PersonMail32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMail32: ImageVector? = null
