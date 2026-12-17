package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailArrowForward16: ImageVector
    get() {
        if (_MailArrowForward16 != null) {
            return _MailArrowForward16!!
        }
        _MailArrowForward16 = ImageVector.Builder(
            name = "MailArrowForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10.8f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(1.4f, -0.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -1.1f, -0.54f)
                lineToRelative(-0.54f, 0.3f)
                lineToRelative(-5f, -2.7f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.6f)
                curveToRelative(-0.32f, 0.16f, -0.65f, 0.3f, -1f, 0.4f)
                close()
                moveTo(6f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(5.4f, -2.6f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineTo(12.1f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.9f, -0.9f)
                horizontalLineToRelative(-1.55f)
                curveTo(9.78f, 5.5f, 9f, 6.28f, 9f, 7.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _MailArrowForward16!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowForward16: ImageVector? = null
