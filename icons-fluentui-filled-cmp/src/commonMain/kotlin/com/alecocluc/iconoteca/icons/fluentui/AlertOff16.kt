package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertOff16: ImageVector
    get() {
        if (_AlertOff16 != null) {
            return _AlertOff16!!
        }
        _AlertOff16 = ImageVector.Builder(
            name = "AlertOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.3f, 12f)
                lineToRelative(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.9f, 4.62f)
                arcTo(4.48f, 4.48f, 0f, false, false, 3.5f, 6.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(8.3f)
                close()
                moveToRelative(2.16f, -0.69f)
                lineToRelative(0.02f, 0.05f)
                lineToRelative(-8.34f, -8.34f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 6.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(0.96f, 2.41f)
                close()
                moveTo(8f, 14.5f)
                arcTo(2f, 2f, 0f, false, true, 6.06f, 13f)
                horizontalLineToRelative(3.88f)
                arcTo(2f, 2f, 0f, false, true, 8f, 14.5f)
                close()
            }
        }.build()
        return _AlertOff16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff16: ImageVector? = null
