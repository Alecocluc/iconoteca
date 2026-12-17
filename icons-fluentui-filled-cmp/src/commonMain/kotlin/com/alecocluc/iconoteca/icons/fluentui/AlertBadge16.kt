package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertBadge16: ImageVector
    get() {
        if (_AlertBadge16 != null) {
            return _AlertBadge16!!
        }
        _AlertBadge16 = ImageVector.Builder(
            name = "AlertBadge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.87f, -4.15f)
                arcTo(4.48f, 4.48f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(0f, 12.5f)
                arcTo(2f, 2f, 0f, false, true, 6.06f, 13f)
                horizontalLineToRelative(3.88f)
                arcTo(2f, 2f, 0f, false, true, 8f, 14.5f)
                close()
                moveTo(12.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _AlertBadge16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge16: ImageVector? = null
