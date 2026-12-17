package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailArrowClockwise24: ImageVector
    get() {
        if (_MailArrowClockwise24 != null) {
            return _MailArrowClockwise24!!
        }
        _MailArrowClockwise24 = ImageVector.Builder(
            name = "MailArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.63f)
                arcTo(6f, 6f, 0f, true, false, 24f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -1.69f, -3.51f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(0.01f)
                horizontalLineTo(19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(0.75f)
                close()
                moveToRelative(-1f, 16f)
                verticalLineTo(12f)
                curveToRelative(-0.46f, 0.32f, -0.97f, 0.59f, -1.5f, 0.79f)
                verticalLineToRelative(4.1f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.61f, -1.75f, 1.61f)
                horizontalLineTo(5.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(9.37f)
                lineToRelative(8.15f, 4.3f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.2f, 0.07f, 0.41f, 0.05f, 0.6f, -0.05f)
                lineToRelative(2.35f, -1.23f)
                curveToRelative(-0.5f, -0.27f, -0.96f, -0.6f, -1.38f, -0.97f)
                lineToRelative(-1.32f, 0.7f)
                lineToRelative(-8.5f, -4.48f)
                verticalLineTo(7.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.61f, 1.75f, -1.61f)
                horizontalLineToRelative(5.79f)
                curveToRelative(0.06f, -0.52f, 0.17f, -1.02f, 0.33f, -1.5f)
                horizontalLineToRelative(-6.3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.26f)
                verticalLineToRelative(9.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                close()
            }
        }.build()
        return _MailArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise24: ImageVector? = null
