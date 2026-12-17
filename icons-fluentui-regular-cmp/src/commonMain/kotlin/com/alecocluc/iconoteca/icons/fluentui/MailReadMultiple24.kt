package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailReadMultiple24: ImageVector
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
                arcTo(1.6f, 1.6f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(8.25f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(7.5f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -0.83f, -1.4f)
                lineToRelative(-7.81f, -4.26f)
                close()
                moveToRelative(-0.36f, 9.3f)
                lineTo(3.86f, 7.26f)
                lineTo(11f, 3.35f)
                lineToRelative(7.14f, 3.9f)
                lineToRelative(-7.14f, 3.9f)
                close()
                moveToRelative(0.36f, 1.52f)
                lineToRelative(7.14f, -3.9f)
                verticalLineToRelative(6.99f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.76f)
                lineToRelative(7.14f, 3.9f)
                curveToRelative(0.22f, 0.12f, 0.5f, 0.12f, 0.72f, 0f)
                close()
                moveTo(21f, 7.5f)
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
