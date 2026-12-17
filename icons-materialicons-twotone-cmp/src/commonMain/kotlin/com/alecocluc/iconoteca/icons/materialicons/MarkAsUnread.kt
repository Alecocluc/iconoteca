package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MarkAsUnread: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(13.5f, 13.33f)
                lineTo(20f, 10f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 12f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-7f)
                lineToRelative(-6.5f, 3.33f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.23f, 7f)
                horizontalLineToRelative(2.6f)
                curveToRelative(-0.06f, -0.47f, -0.36f, -0.94f, -0.79f, -1.17f)
                lineTo(10.5f, 2f)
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
                moveToRelative(0f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(-7f)
                lineToRelative(6.5f, 3.33f)
                lineTo(20f, 12f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-6.5f, -5.67f)
                lineTo(7f, 10f)
                horizontalLineToRelative(13f)
                lineToRelative(-6.5f, 3.33f)
                close()
            }
        }.build()
        return _MarkAsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkAsUnread: ImageVector? = null
