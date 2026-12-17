package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRead48: ImageVector
    get() {
        if (_MailRead48 != null) {
            return _MailRead48!!
        }
        _MailRead48 = ImageVector.Builder(
            name = "MailRead48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.15f, 4.69f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 5.7f, 0f)
                lineToRelative(13.75f, 7.04f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 2.6f, 2.51f)
                lineTo(24f, 24.35f)
                lineTo(4.83f, 14.18f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 2.57f, -2.45f)
                lineTo(21.15f, 4.7f)
                close()
                moveTo(4.04f, 16.59f)
                curveToRelative(-0.03f, 0.23f, -0.04f, 0.47f, -0.04f, 0.7f)
                verticalLineToRelative(16.46f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineTo(17.3f)
                curveToRelative(0f, -0.22f, -0.01f, -0.43f, -0.03f, -0.64f)
                lineTo(24.58f, 26.87f)
                curveToRelative(-0.36f, 0.2f, -0.8f, 0.2f, -1.17f, 0f)
                lineTo(4.04f, 16.58f)
                close()
            }
        }.build()
        return _MailRead48!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead48: ImageVector? = null
