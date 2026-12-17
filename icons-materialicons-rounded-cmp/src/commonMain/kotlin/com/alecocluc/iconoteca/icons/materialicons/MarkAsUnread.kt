package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MarkAsUnread: ImageVector
    get() {
        if (_MarkAsUnread != null) {
            return _MarkAsUnread!!
        }
        _MarkAsUnread = ImageVector.Builder(
            name = "MarkAsUnread",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.23f, 7f)
                horizontalLineToRelative(2.6f)
                curveToRelative(-0.06f, -0.47f, -0.36f, -0.94f, -0.79f, -1.17f)
                lineTo(11.4f, 2.45f)
                curveToRelative(-0.56f, -0.29f, -1.23f, -0.29f, -1.8f, -0.01f)
                lineTo(2.8f, 5.83f)
                curveToRelative(-0.48f, 0.26f, -0.8f, 0.81f, -0.8f, 1.34f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineTo(7.4f)
                lineTo(10.5f, 4f)
                lineToRelative(5.73f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 8f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 3.46f)
                curveToRelative(0f, 0.33f, -0.19f, 0.64f, -0.48f, 0.79f)
                lineToRelative(-5.61f, 2.88f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -0.81f, 0f)
                lineToRelative(-5.61f, -2.88f)
                arcToRelative(0.887f, 0.887f, 0f, true, true, 0.81f, -1.58f)
                lineToRelative(5.2f, 2.67f)
                lineToRelative(5.2f, -2.67f)
                curveToRelative(0.6f, -0.31f, 1.3f, 0.12f, 1.3f, 0.79f)
                close()
            }
        }.build()
        return _MarkAsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkAsUnread: ImageVector? = null
