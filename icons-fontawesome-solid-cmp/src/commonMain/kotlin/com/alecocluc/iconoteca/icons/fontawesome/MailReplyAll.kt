package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MailReplyAll: ImageVector
    get() {
        if (_MailReplyAll != null) {
            return _MailReplyAll!!
        }
        _MailReplyAll = ImageVector.Builder(
            name = "MailReplyAll",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(332.2f, 18.4f)
                curveToRelative(12f, 5f, 19.8f, 16.6f, 19.8f, 29.6f)
                lineToRelative(0f, 80f)
                lineToRelative(48f, 0f)
                curveToRelative(97.2f, 0f, 176f, 78.8f, 176f, 176f)
                curveToRelative(0f, 113.3f, -81.5f, 163.9f, -100.2f, 174.1f)
                curveToRelative(-2.5f, 1.4f, -5.3f, 1.9f, -8.1f, 1.9f)
                curveToRelative(-10.9f, 0f, -19.7f, -8.9f, -19.7f, -19.7f)
                curveToRelative(0f, -7.5f, 4.3f, -14.4f, 9.8f, -19.5f)
                curveToRelative(9.4f, -8.8f, 22.2f, -26.4f, 22.2f, -56.7f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 12.9f, -7.8f, 24.6f, -19.8f, 29.6f)
                reflectiveCurveToRelative(-25.7f, 2.2f, -34.9f, -6.9f)
                lineToRelative(-160f, -160f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(160f, -160f)
                curveToRelative(9.2f, -9.2f, 22.9f, -11.9f, 34.9f, -6.9f)
                close()
                moveTo(205.6f, 23.1f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineTo(54.6f, 208f)
                lineTo(205.6f, 358.9f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineTo(10f, 231.2f)
                curveToRelative(-6.4f, -6f, -10f, -14.4f, -10f, -23.2f)
                reflectiveCurveToRelative(3.6f, -17.2f, 10f, -23.2f)
                lineTo(171.6f, 23.1f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                close()
            }
        }.build()
        return _MailReplyAll!!
    }

@Suppress("ObjectPropertyName")
private var _MailReplyAll: ImageVector? = null
