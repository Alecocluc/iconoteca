package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailEdit32: ImageVector
    get() {
        if (_MailEdit32 != null) {
            return _MailEdit32!!
        }
        _MailEdit32 = ImageVector.Builder(
            name = "MailEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 4f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(8.97f)
                curveToRelative(0.12f, -0.36f, 0.3f, -0.7f, 0.5f, -1f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 21.5f)
                verticalLineTo(10.35f)
                lineToRelative(12.76f, 7.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(29f, 10.35f)
                verticalLineToRelative(4.24f)
                curveToRelative(0.34f, 0.07f, 0.68f, 0.18f, 1f, 0.33f)
                verticalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                close()
                moveTo(29f, 8.5f)
                verticalLineToRelative(0.7f)
                lineToRelative(-13f, 7.23f)
                lineTo(3f, 9.2f)
                verticalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 29f, 8.5f)
                close()
                moveToRelative(1.14f, 12.42f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.69f, -1.21f)
                lineToRelative(8.56f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _MailEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _MailEdit32: ImageVector? = null
