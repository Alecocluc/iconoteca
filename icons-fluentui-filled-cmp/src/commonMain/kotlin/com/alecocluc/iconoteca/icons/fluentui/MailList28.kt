package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailList28: ImageVector
    get() {
        if (_MailList28 != null) {
            return _MailList28!!
        }
        _MailList28 = ImageVector.Builder(
            name = "MailList28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.08f, 6.28f)
                arcTo(1.75f, 1.75f, 0f, false, true, 15.17f, 5f)
                horizontalLineToRelative(-9.1f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 8.26f)
                verticalLineToRelative(0.18f)
                lineToRelative(11f, 5.72f)
                lineToRelative(7.03f, -3.65f)
                horizontalLineToRelative(-4.28f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.9f, -3.25f)
                arcToRelative(1.76f, 1.76f, 0f, false, true, -0.77f, -0.97f)
                close()
                moveToRelative(9.2f, 4.22f)
                lineToRelative(-9.93f, 5.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(3f, 10.12f)
                verticalLineToRelative(9.81f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 23f)
                horizontalLineToRelative(15.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 25f, 19.74f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(-0.72f)
                close()
                moveTo(16f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(16.75f, 5f)
                lineToRelative(-0.14f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.14f, 1.49f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(16f, 8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MailList28!!
    }

@Suppress("ObjectPropertyName")
private var _MailList28: ImageVector? = null
