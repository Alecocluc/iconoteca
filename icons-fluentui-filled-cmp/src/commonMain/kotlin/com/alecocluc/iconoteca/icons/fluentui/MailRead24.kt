package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRead24: ImageVector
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
                moveTo(10.8f, 2.34f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.4f, 0f)
                lineToRelative(7.74f, 4.83f)
                lineToRelative(0.22f, 0.16f)
                lineTo(12f, 12.15f)
                lineTo(2.83f, 7.33f)
                lineToRelative(0.23f, -0.16f)
                lineToRelative(7.75f, -4.83f)
                close()
                moveTo(2.06f, 8.62f)
                curveToRelative(-0.03f, 0.15f, -0.05f, 0.3f, -0.05f, 0.46f)
                verticalLineToRelative(7.67f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(9.08f)
                curveToRelative(0f, -0.16f, -0.02f, -0.32f, -0.05f, -0.47f)
                lineToRelative(-9.6f, 5.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-9.6f, -5.04f)
                close()
            }
        }.build()
        return _MailRead24!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead24: ImageVector? = null
