package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailProhibited24: ImageVector
    get() {
        if (_MailProhibited24 != null) {
            return _MailProhibited24!!
        }
        _MailProhibited24 = ImageVector.Builder(
            name = "MailProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                curveToRelative(0f, 0.83f, 0.26f, 1.6f, 0.7f, 2.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -6.25f, 3.3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.43f, 1.42f, 0.69f, 2.25f, 0.69f)
                close()
                moveToRelative(0f, 2.5f)
                curveToRelative(1.75f, 0f, 3.33f, -0.69f, 4.5f, -1.81f)
                verticalLineToRelative(5.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(8.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineToRelative(2.41f, -1.26f)
                curveToRelative(0.84f, 0.38f, 1.76f, 0.6f, 2.74f, 0.6f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(6.25f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, 1.8f, 7.47f)
                lineToRelative(-1.3f, 0.68f)
                lineToRelative(-9.98f, -5.23f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                close()
            }
        }.build()
        return _MailProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _MailProhibited24: ImageVector? = null
