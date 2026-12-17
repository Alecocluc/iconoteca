package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAlert24: ImageVector
    get() {
        if (_MailAlert24 != null) {
            return _MailAlert24!!
        }
        _MailAlert24 = ImageVector.Builder(
            name = "MailAlert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                lineToRelative(-0.95f, 0.8f)
                curveToRelative(-0.3f, 0.26f, -0.46f, 0.39f, -0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, 0.65f)
                curveToRelative(0.1f, 0.05f, 0.3f, 0.05f, 0.7f, 0.05f)
                horizontalLineToRelative(9.02f)
                curveToRelative(0.4f, 0f, 0.6f, 0f, 0.7f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, -0.66f)
                curveToRelative(-0.05f, -0.1f, -0.2f, -0.23f, -0.5f, -0.49f)
                lineTo(21.5f, 8f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveTo(19f, 11f)
                curveToRelative(-0.22f, 0.58f, -0.8f, 1f, -1.5f, 1f)
                curveToRelative(-0.69f, 0f, -1.28f, -0.42f, -1.5f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(3f, 5.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1.93f)
                lineToRelative(-0.13f, 0.35f)
                arcTo(2.59f, 2.59f, 0f, false, true, 17.5f, 13f)
                curveToRelative(-0.82f, 0f, -1.56f, -0.37f, -2.05f, -0.96f)
                lineToRelative(-3.1f, 1.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                close()
                moveToRelative(-10f, -4.6f)
                lineTo(14.2f, 11f)
                horizontalLineToRelative(-1.73f)
                curveToRelative(-0.12f, -0.01f, -0.37f, -0.03f, -0.61f, -0.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.73f, -1.99f)
                curveToRelative(0.12f, -0.24f, 0.3f, -0.41f, 0.38f, -0.5f)
                lineToRelative(0.38f, -0.32f)
                lineToRelative(0.6f, -0.51f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.34f, 0.04f, -0.68f, 0.1f, -1f)
                horizontalLineTo(5.07f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.04f, 2.92f)
                lineTo(12f, 12.15f)
                close()
            }
        }.build()
        return _MailAlert24!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert24: ImageVector? = null
