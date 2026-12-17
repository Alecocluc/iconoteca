package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAttach24: ImageVector
    get() {
        if (_MailAttach24 != null) {
            return _MailAttach24!!
        }
        _MailAttach24 = ImageVector.Builder(
            name = "MailAttach24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.95f, 4.1f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, 2.94f, 2.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.08f)
                lineToRelative(-4.18f, 4.18f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, -0.95f, -0.95f)
                lineToRelative(3.83f, -3.82f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3.83f, 3.82f)
                arcToRelative(2.17f, 2.17f, 0f, true, false, 3.07f, 3.07f)
                lineToRelative(4.32f, -4.32f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.13f, -5f)
                lineToRelative(-3.67f, 3.68f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3.67f, -3.68f)
                close()
                moveToRelative(-5.44f, 4.38f)
                curveToRelative(0.3f, 0.3f, 0.68f, 0.47f, 1.07f, 0.5f)
                curveToRelative(-0.54f, 0.77f, -0.71f, 1.72f, -0.5f, 2.6f)
                lineToRelative(-1.08f, 0.57f)
                lineToRelative(-9.98f, -5.23f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5.06f, 4f)
                horizontalLineTo(14.52f)
                lineTo(12.51f, 6f)
                curveToRelative(-0.68f, 0.68f, -0.68f, 1.8f, 0f, 2.47f)
                close()
                moveToRelative(1.26f, 4.43f)
                lineToRelative(0.15f, 0.16f)
                arcToRelative(3.17f, 3.17f, 0f, false, false, 4.49f, 0f)
                lineToRelative(3.58f, -3.59f)
                verticalLineToRelative(7.26f)
                arcTo(3.25f, 3.25f, 0f, false, true, 18.93f, 20f)
                horizontalLineTo(5.24f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.23f, -3.06f)
                lineTo(2f, 16.74f)
                verticalLineTo(8.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.11f, 0.48f, 0.11f, 0.7f, 0f)
                lineToRelative(1.42f, -0.75f)
                close()
            }
        }.build()
        return _MailAttach24!!
    }

@Suppress("ObjectPropertyName")
private var _MailAttach24: ImageVector? = null
