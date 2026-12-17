package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailEdit24: ImageVector
    get() {
        if (_MailEdit24 != null) {
            return _MailEdit24!!
        }
        _MailEdit24 = ImageVector.Builder(
            name = "MailEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 3f)
                horizontalLineTo(5.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.26f)
                verticalLineToRelative(9.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 19f)
                horizontalLineToRelative(6.47f)
                curveToRelative(0.18f, -0.42f, 0.44f, -0.8f, 0.77f, -1.14f)
                lineToRelative(0.37f, -0.36f)
                horizontalLineTo(5.1f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(8.37f)
                lineToRelative(8.15f, 4.3f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.2f, 0.07f, 0.41f, 0.05f, 0.6f, -0.05f)
                lineToRelative(8.15f, -4.29f)
                verticalLineToRelative(2.64f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 1.5f, 0.25f)
                verticalLineTo(6.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18.74f, 3f)
                close()
                moveTo(5.25f, 4.5f)
                horizontalLineToRelative(13.64f)
                curveToRelative(0.9f, 0.08f, 1.61f, 0.83f, 1.61f, 1.75f)
                verticalLineToRelative(0.43f)
                lineTo(12f, 11.15f)
                lineTo(3.5f, 6.68f)
                verticalLineTo(6.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                close()
                moveToRelative(13.85f, 8.17f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _MailEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _MailEdit24: ImageVector? = null
