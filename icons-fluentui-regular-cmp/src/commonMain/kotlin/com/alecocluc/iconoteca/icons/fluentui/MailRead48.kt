package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRead48: ImageVector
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
                moveTo(22.3f, 6.92f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.4f, 0f)
                lineToRelative(13.76f, 7.04f)
                curveToRelative(0.65f, 0.33f, 1.18f, 0.84f, 1.53f, 1.45f)
                lineTo(24f, 24.35f)
                lineToRelative(-16.96f, -9f)
                curveToRelative(0.36f, -0.58f, 0.87f, -1.07f, 1.5f, -1.4f)
                lineTo(22.3f, 6.93f)
                close()
                moveTo(6.5f, 17.89f)
                lineToRelative(16.91f, 8.98f)
                curveToRelative(0.37f, 0.2f, 0.8f, 0.2f, 1.17f, 0f)
                lineToRelative(16.92f, -8.9f)
                verticalLineToRelative(15.78f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(17.89f)
                close()
                moveTo(26.85f, 4.7f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -5.7f, 0f)
                lineTo(7.4f, 11.73f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 17.3f)
                verticalLineToRelative(16.45f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineTo(17.3f)
                curveToRelative(0f, -2.35f, -1.31f, -4.5f, -3.4f, -5.57f)
                lineTo(26.85f, 4.7f)
                close()
            }
        }.build()
        return _MailRead48!!
    }

@Suppress("ObjectPropertyName")
private var _MailRead48: ImageVector? = null
