package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRead28: ImageVector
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
                moveTo(12.24f, 2.84f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.53f, 0f)
                lineToRelative(8.25f, 4.4f)
                curveToRelative(0.45f, 0.24f, 0.83f, 0.57f, 1.14f, 0.95f)
                lineTo(14f, 13.9f)
                lineTo(2.84f, 8.19f)
                curveToRelative(0.3f, -0.38f, 0.7f, -0.7f, 1.15f, -0.95f)
                lineToRelative(8.25f, -4.4f)
                close()
                moveTo(2.14f, 9.52f)
                curveToRelative(-0.09f, 0.33f, -0.14f, 0.68f, -0.14f, 1.03f)
                verticalLineToRelative(8.7f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 23f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 19.25f)
                verticalLineToRelative(-8.7f)
                curveToRelative(0f, -0.35f, -0.05f, -0.7f, -0.14f, -1.03f)
                lineToRelative(-11.52f, 5.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, 0f)
                lineTo(2.15f, 9.52f)
                close()
            }
        }.build()
        return _MailRead28!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead28: ImageVector? = null
