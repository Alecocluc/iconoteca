package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailReadMultiple24: ImageVector
    get() {
        if (_MailReadMultiple24 != null) {
            return _MailReadMultiple24!!
        }
        _MailReadMultiple24 = ImageVector.Builder(
            name = "MailReadMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.36f, 1.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.72f, 0f)
                lineTo(2.83f, 6.1f)
                curveToRelative(-0.17f, 0.1f, -0.31f, 0.21f, -0.44f, 0.35f)
                lineToRelative(8.61f, 4.7f)
                lineToRelative(8.6f, -4.7f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -0.43f, -0.35f)
                lineToRelative(-7.81f, -4.26f)
                close()
                moveTo(2f, 15.75f)
                verticalLineToRelative(-7.8f)
                lineToRelative(8.64f, 4.7f)
                curveToRelative(0.22f, 0.13f, 0.5f, 0.13f, 0.72f, 0f)
                lineTo(20f, 7.96f)
                verticalLineToRelative(7.8f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                close()
                moveToRelative(19f, -8.24f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.59f, 1.5f, 2.74f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-9f)
                curveToRelative(-1.15f, 0f, -2.16f, -0.6f, -2.74f, -1.5f)
                horizontalLineToRelative(11.74f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21f, 16.25f)
                verticalLineTo(7.51f)
                close()
            }
        }.build()
        return _MailReadMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple24: ImageVector? = null
