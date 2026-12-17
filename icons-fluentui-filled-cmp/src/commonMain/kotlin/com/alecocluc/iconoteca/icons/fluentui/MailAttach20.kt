package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAttach20: ImageVector
    get() {
        if (_MailAttach20 != null) {
            return _MailAttach20!!
        }
        _MailAttach20 = ImageVector.Builder(
            name = "MailAttach20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.3f, 8.7f)
                curveToRelative(0.2f, 0.2f, 0.44f, 0.32f, 0.7f, 0.39f)
                curveToRelative(-0.21f, 0.43f, -0.29f, 0.91f, -0.23f, 1.38f)
                lineToRelative(-0.77f, 0.45f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(8.37f)
                lineTo(10.3f, 6.58f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                close()
                moveToRelative(0.78f, 2.74f)
                arcToRelative(2.57f, 2.57f, 0f, false, false, 4.04f, 0.55f)
                lineTo(18f, 9.12f)
                verticalLineToRelative(5.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineToRelative(0.83f, -0.49f)
                close()
                moveToRelative(4.15f, -6.96f)
                arcToRelative(1.62f, 1.62f, 0f, false, true, 2.3f, 2.3f)
                horizontalLineToRelative(-0.02f)
                lineToRelative(-3.85f, 3.85f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.56f, 0.56f, 0f, true, true, -0.78f, -0.8f)
                lineToRelative(3.48f, -3.48f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-3.5f, 3.49f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, 2.21f, 2.2f)
                lineToRelative(0.01f, -0.01f)
                lineToRelative(3.88f, -3.87f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(2.63f, 2.63f, 0f, false, false, -3.72f, -3.7f)
                lineToRelative(-3.57f, 3.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3.58f, -3.56f)
                close()
            }
        }.build()
        return _MailAttach20!!
    }

@Suppress("ObjectPropertyName")
private var _MailAttach20: ImageVector? = null
