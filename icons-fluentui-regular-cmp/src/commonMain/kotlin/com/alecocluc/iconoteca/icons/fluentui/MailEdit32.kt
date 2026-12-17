package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailEdit32: ImageVector
    get() {
        if (_MailEdit32 != null) {
            return _MailEdit32!!
        }
        _MailEdit32 = ImageVector.Builder(
            name = "MailEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(6.42f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, -2f, -0.42f)
                verticalLineToRelative(-2.83f)
                lineToRelative(-11.53f, 6.21f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(4f, 11.68f)
                verticalLineToRelative(9.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(10.38f)
                lineToRelative(-0.43f, 0.43f)
                curveToRelative(-0.44f, 0.45f, -0.78f, 0.98f, -0.98f, 1.57f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 21.5f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(14f, 7.36f)
                lineTo(28f, 9.4f)
                verticalLineToRelative(-0.9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(0.9f)
                lineToRelative(12f, 6.46f)
                close()
                moveToRelative(14.14f, 5.06f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.69f, -1.21f)
                lineToRelative(8.56f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _MailEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _MailEdit32: ImageVector? = null
