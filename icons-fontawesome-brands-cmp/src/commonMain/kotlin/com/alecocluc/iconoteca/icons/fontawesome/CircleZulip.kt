package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CircleZulip: ImageVector
    get() {
        if (_CircleZulip != null) {
            return _CircleZulip!!
        }
        _CircleZulip = ImageVector.Builder(
            name = "CircleZulip",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                close()
                moveTo(243.5f, 240f)
                curveToRelative(1.2f, -1.9f, -0.9f, -4.2f, -2.6f, -2.8f)
                lineToRelative(-89f, 79.5f)
                curveToRelative(-9.2f, 7.2f, -15.2f, 19.1f, -15.2f, 32.5f)
                curveToRelative(0f, 21.9f, 16f, 39.8f, 35.7f, 39.8f)
                lineToRelative(167.3f, 0f)
                curveToRelative(19.6f, 0f, 35.7f, -17.9f, 35.7f, -39.8f)
                curveToRelative(0f, -21.9f, -16.1f, -39.7f, -35.7f, -39.8f)
                lineToRelative(-126.6f, 0f)
                curveToRelative(-1.9f, 0f, -3f, -2.3f, -2.1f, -4.1f)
                lineTo(243.5f, 240f)
                close()
                moveTo(172.4f, 123.1f)
                curveToRelative(-19.6f, 0f, -35.7f, 17.9f, -35.7f, 39.8f)
                reflectiveCurveToRelative(16f, 39.8f, 35.7f, 39.8f)
                lineToRelative(126.6f, 0f)
                curveToRelative(1.9f, 0f, 3.1f, 2.2f, 2.2f, 4.1f)
                lineTo(268.5f, 272f)
                curveToRelative(-1.2f, 1.9f, 0.9f, 4.2f, 2.6f, 2.8f)
                lineToRelative(89f, -79.5f)
                curveToRelative(9.2f, -7.2f, 15.2f, -19.1f, 15.2f, -32.5f)
                curveToRelative(0f, -21.9f, -16f, -39.7f, -35.7f, -39.8f)
                lineToRelative(-167.3f, 0f)
                close()
            }
        }.build()
        return _CircleZulip!!
    }

@Suppress("ObjectPropertyName")
private var _CircleZulip: ImageVector? = null
