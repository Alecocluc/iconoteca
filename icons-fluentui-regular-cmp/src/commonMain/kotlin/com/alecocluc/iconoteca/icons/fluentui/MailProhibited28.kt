package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailProhibited28: ImageVector
    get() {
        if (_MailProhibited28 != null) {
            return _MailProhibited28!!
        }
        _MailProhibited28 = ImageVector.Builder(
            name = "MailProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -2.97f, -0.97f)
                lineToRelative(7f, -7f)
                arcToRelative(5f, 5f, 0f, false, true, -4.03f, 7.97f)
                close()
                moveToRelative(2.97f, -9.03f)
                lineToRelative(-7f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 7f, -7f)
                close()
                moveToRelative(0.03f, 10.9f)
                verticalLineToRelative(5.52f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                horizontalLineTo(6.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(10.9f)
                lineToRelative(9.15f, 4.77f)
                lineToRelative(0.12f, 0.04f)
                curveToRelative(0.19f, 0.07f, 0.4f, 0.05f, 0.58f, -0.04f)
                lineToRelative(2.8f, -1.46f)
                curveToRelative(-0.52f, -0.26f, -1f, -0.58f, -1.44f, -0.94f)
                lineToRelative(-1.71f, 0.88f)
                lineToRelative(-9.5f, -4.94f)
                verticalLineToRelative(-1.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                horizontalLineToRelative(6.82f)
                curveToRelative(0.07f, -0.52f, 0.19f, -1.02f, 0.36f, -1.5f)
                horizontalLineTo(6.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 8.26f)
                verticalLineToRelative(11.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 23f)
                horizontalLineToRelative(15.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 25f, 19.74f)
                verticalLineTo(13.5f)
                curveToRelative(-0.46f, 0.35f, -0.96f, 0.64f, -1.5f, 0.88f)
                close()
            }
        }.build()
        return _MailProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _MailProhibited28: ImageVector? = null
