package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailOff24: ImageVector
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
                curveToRelative(-0.8f, 0.52f, -1.35f, 1.4f, -1.45f, 2.4f)
                lineToRelative(8.07f, 4.23f)
                lineToRelative(2.43f, 2.42f)
                lineToRelative(-0.17f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                lineToRelative(1.79f, 1.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(12.02f, 9.9f)
                lineToRelative(6.26f, 6.26f)
                curveToRelative(0.28f, -0.48f, 0.44f, -1.04f, 0.44f, -1.63f)
                verticalLineTo(8.61f)
                lineToRelative(-6.7f, 3.5f)
                close()
                moveTo(7.18f, 4f)
                lineToRelative(7f, 7f)
                lineToRelative(7.8f, -4.08f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18.75f, 4f)
                horizontalLineTo(7.18f)
                close()
            }
        }.build()
        return _MailOff24!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff24: ImageVector? = null
