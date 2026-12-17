package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAlert28: ImageVector
    get() {
        if (_MailAlert28 != null) {
            return _MailAlert28!!
        }
        _MailAlert28 = ImageVector.Builder(
            name = "MailAlert28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 1f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16f, 5.5f)
                verticalLineTo(8f)
                lineToRelative(-1.62f, 1.88f)
                curveToRelative(-0.22f, 0.25f, -0.33f, 0.37f, -0.36f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.28f, 0.6f)
                curveToRelative(0.1f, 0.05f, 0.26f, 0.05f, 0.6f, 0.05f)
                horizontalLineToRelative(11.2f)
                curveToRelative(0.33f, 0f, 0.5f, 0f, 0.6f, -0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.27f, -0.6f)
                curveToRelative(-0.03f, -0.1f, -0.14f, -0.23f, -0.35f, -0.48f)
                lineTo(25f, 8f)
                verticalLineTo(5.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 1f)
                close()
                moveToRelative(0f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(-4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-7.43f, -3.95f)
                curveToRelative(0.07f, -0.23f, 0.2f, -0.4f, 0.27f, -0.5f)
                lineToRelative(0.27f, -0.31f)
                lineToRelative(1.4f, -1.61f)
                verticalLineTo(5.5f)
                lineToRelative(0.01f, -0.5f)
                horizontalLineTo(6.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 8.26f)
                verticalLineToRelative(0.18f)
                lineToRelative(11f, 5.72f)
                lineToRelative(3.52f, -1.83f)
                lineToRelative(-0.02f, -0.32f)
                horizontalLineToRelative(-3.04f)
                curveToRelative(-0.12f, -0.01f, -0.33f, -0.03f, -0.56f, -0.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.83f, -1.83f)
                close()
                moveTo(20.5f, 15f)
                arcToRelative(3f, 3f, 0f, false, true, -2.44f, -1.26f)
                lineToRelative(-3.71f, 1.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(3f, 10.12f)
                verticalLineToRelative(9.81f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 23f)
                horizontalLineToRelative(15.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 25f, 19.74f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
            }
        }.build()
        return _MailAlert28!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert28: ImageVector? = null
