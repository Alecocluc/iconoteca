package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRead24: ImageVector
    get() {
        if (_MailRead24 != null) {
            return _MailRead24!!
        }
        _MailRead24 = ImageVector.Builder(
            name = "MailRead24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.2f, 2.34f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.4f, 0f)
                lineTo(3.07f, 7.17f)
                arcTo(2.25f, 2.25f, 0f, false, false, 2f, 9.08f)
                verticalLineToRelative(7.67f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(9.08f)
                curveToRelative(0f, -0.77f, -0.4f, -1.5f, -1.06f, -1.9f)
                lineTo(13.2f, 2.33f)
                close()
                moveTo(11.6f, 3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.8f, 0f)
                lineToRelative(7.24f, 4.52f)
                lineTo(12f, 12.15f)
                lineTo(4.36f, 8.13f)
                lineTo(11.6f, 3.6f)
                close()
                moveTo(3.5f, 9.37f)
                lineToRelative(8.15f, 4.3f)
                curveToRelative(0.22f, 0.1f, 0.48f, 0.1f, 0.7f, 0f)
                lineToRelative(8.15f, -4.3f)
                verticalLineToRelative(7.38f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(9.37f)
                close()
            }
        }.build()
        return _MailRead24!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead24: ImageVector? = null
