package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailOff24: ImageVector
    get() {
        if (_MailOff24 != null) {
            return _MailOff24!!
        }
        _MailOff24 = ImageVector.Builder(
            name = "MailOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.25f, 1.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                lineToRelative(1.79f, 1.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(17.44f, 18.5f)
                horizontalLineTo(5.1f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(9.37f)
                lineToRelative(8.15f, 4.3f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.2f, 0.07f, 0.41f, 0.05f, 0.6f, -0.05f)
                lineToRelative(0.17f, -0.08f)
                lineToRelative(4.92f, 4.92f)
                close()
                moveToRelative(-7.36f, -7.36f)
                lineTo(3.5f, 7.68f)
                verticalLineTo(7.1f)
                curveToRelative(0.06f, -0.67f, 0.49f, -1.23f, 1.07f, -1.47f)
                lineToRelative(5.51f, 5.5f)
                close()
                moveTo(20.5f, 7.68f)
                lineTo(14.18f, 11f)
                lineToRelative(1.11f, 1.11f)
                lineToRelative(5.21f, -2.74f)
                verticalLineToRelative(7.52f)
                lineToRelative(-0.07f, 0.36f)
                lineToRelative(1.13f, 1.13f)
                curveToRelative(0.28f, -0.48f, 0.44f, -1.04f, 0.44f, -1.63f)
                verticalLineTo(7.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18.74f, 4f)
                horizontalLineTo(7.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineTo(18.9f)
                curveToRelative(0.9f, 0.08f, 1.61f, 0.83f, 1.61f, 1.75f)
                verticalLineToRelative(0.43f)
                close()
            }
        }.build()
        return _MailOff24!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff24: ImageVector? = null
