package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BrowserUpdated: ImageVector
    get() {
        if (_BrowserUpdated != null) {
            return _BrowserUpdated!!
        }
        _BrowserUpdated = ImageVector.Builder(
            name = "BrowserUpdated",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 13f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-3f)
                lineToRelative(1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                lineToRelative(1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-7f, 2f)
                lineToRelative(-5f, -5f)
                lineToRelative(1.41f, -1.41f)
                lineTo(14f, 11.17f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8.17f)
                lineToRelative(2.59f, -2.58f)
                lineTo(20f, 10f)
                lineToRelative(-5f, 5f)
                close()
            }
        }.build()
        return _BrowserUpdated!!
    }

@Suppress("ObjectPropertyName")
private var _BrowserUpdated: ImageVector? = null
