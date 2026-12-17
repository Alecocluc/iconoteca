package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAttach24: ImageVector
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
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.07f, 0.08f)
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
                moveToRelative(-4.87f, 7.48f)
                lineToRelative(-1.08f, 0.57f)
                lineToRelative(-8.5f, -4.47f)
                verticalLineTo(7.1f)
                curveToRelative(0.08f, -0.9f, 0.83f, -1.6f, 1.75f, -1.6f)
                horizontalLineToRelative(7.77f)
                lineToRelative(1.5f, -1.5f)
                horizontalLineTo(5.06f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.25f, 3.06f)
                horizontalLineToRelative(13.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.06f, -3.25f)
                verticalLineTo(9.48f)
                lineToRelative(-1.5f, 1.5f)
                verticalLineToRelative(5.91f)
                curveToRelative(-0.08f, 0.9f, -0.83f, 1.6f, -1.75f, 1.6f)
                horizontalLineTo(5.11f)
                curveToRelative(-0.9f, -0.08f, -1.61f, -0.83f, -1.61f, -1.75f)
                verticalLineTo(9.37f)
                lineToRelative(8.15f, 4.29f)
                lineToRelative(0.1f, 0.04f)
                curveToRelative(0.19f, 0.07f, 0.4f, 0.06f, 0.6f, -0.04f)
                lineToRelative(1.42f, -0.75f)
                curveToRelative(-0.34f, -0.4f, -0.57f, -0.85f, -0.69f, -1.33f)
                close()
            }
        }.build()
        return _MailAttach24!!
    }

@Suppress("ObjectPropertyName")
private var _MailAttach24: ImageVector? = null
