package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailAttach20: ImageVector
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
                moveToRelative(10.77f, 10.47f)
                lineToRelative(-0.77f, 0.45f)
                lineTo(3f, 6.8f)
                verticalLineToRelative(-0.3f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                horizontalLineToRelative(7.38f)
                lineToRelative(1f, -1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.12f)
                lineToRelative(-1f, 1f)
                verticalLineToRelative(4.38f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7.96f)
                lineToRelative(6.75f, 3.97f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                lineToRelative(0.83f, -0.49f)
                curveToRelative(-0.17f, -0.3f, -0.28f, -0.63f, -0.31f, -0.97f)
                close()
                moveToRelative(4.46f, -6f)
                arcToRelative(1.62f, 1.62f, 0f, false, true, 2.3f, 2.3f)
                lineToRelative(-0.02f, 0.01f)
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
