package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailEdit24: ImageVector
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
                moveTo(22f, 11.26f)
                verticalLineTo(7.61f)
                lineToRelative(-9.65f, 5.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 7.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 19f)
                horizontalLineToRelative(6.47f)
                curveToRelative(0.18f, -0.42f, 0.44f, -0.8f, 0.77f, -1.14f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(3.29f, 3.29f, 0f, false, true, 3.61f, -0.7f)
                close()
                moveTo(18.75f, 3f)
                horizontalLineTo(5.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.04f, 2.92f)
                lineTo(12f, 11.15f)
                lineToRelative(9.98f, -5.23f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18.75f, 3f)
                close()
                moveToRelative(0.35f, 9.67f)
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
