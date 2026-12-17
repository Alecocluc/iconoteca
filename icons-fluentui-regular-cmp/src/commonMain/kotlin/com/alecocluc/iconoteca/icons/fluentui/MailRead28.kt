package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRead28: ImageVector
    get() {
        if (_MailRead28 != null) {
            return _MailRead28!!
        }
        _MailRead28 = ImageVector.Builder(
            name = "MailRead28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.94f, 4.16f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.12f, 0f)
                lineToRelative(8.25f, 4.4f)
                curveToRelative(0.17f, 0.1f, 0.33f, 0.2f, 0.47f, 0.34f)
                lineToRelative(-9.78f, 5f)
                lineToRelative(-9.78f, -5f)
                curveToRelative(0.14f, -0.13f, 0.3f, -0.24f, 0.47f, -0.34f)
                lineToRelative(8.25f, -4.4f)
                close()
                moveToRelative(-9.41f, 6.07f)
                lineToRelative(10.13f, 5.19f)
                curveToRelative(0.21f, 0.1f, 0.47f, 0.1f, 0.68f, 0f)
                lineToRelative(10.14f, -5.2f)
                lineToRelative(0.02f, 0.33f)
                verticalLineToRelative(8.7f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-8.7f)
                curveToRelative(0f, -0.1f, 0.01f, -0.22f, 0.03f, -0.32f)
                close()
                moveToRelative(12.24f, -7.39f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.53f, 0f)
                lineToRelative(-8.25f, 4.4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 10.55f)
                verticalLineToRelative(8.7f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 23f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 19.25f)
                verticalLineToRelative(-8.7f)
                curveToRelative(0f, -1.38f, -0.76f, -2.66f, -1.98f, -3.3f)
                lineToRelative(-8.25f, -4.4f)
                close()
            }
        }.build()
        return _MailRead28!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead28: ImageVector? = null
