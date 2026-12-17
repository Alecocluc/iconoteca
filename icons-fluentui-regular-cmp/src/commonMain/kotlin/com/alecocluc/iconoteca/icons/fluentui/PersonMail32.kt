package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonMail32: ImageVector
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
                moveTo(21f, 9f)
                arcTo(7f, 7f, 0f, true, true, 7f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcTo(5f, 5f, 0f, true, false, 9f, 9f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(5.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                curveToRelative(2.17f, 1.37f, 5.1f, 2.2f, 8.29f, 2.2f)
                curveToRelative(-0.3f, -0.6f, -0.47f, -1.28f, -0.47f, -2f)
                curveToRelative(-2.67f, -0.09f, -5.04f, -0.81f, -6.74f, -1.9f)
                curveTo(4.94f, 24.96f, 4f, 23.48f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0f, -0.72f, 0.17f, -1.4f, 0.47f, -2f)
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
