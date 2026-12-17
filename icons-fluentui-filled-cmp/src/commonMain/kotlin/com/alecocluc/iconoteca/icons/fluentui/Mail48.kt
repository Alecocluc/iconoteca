package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail48: ImageVector
    get() {
        if (_Mail48 != null) {
            return _Mail48!!
        }
        _Mail48 = ImageVector.Builder(
            name = "Mail48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.02f, 13.75f)
                arcTo(6.25f, 6.25f, 0f, false, true, 10.25f, 8f)
                horizontalLineToRelative(27.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 6.24f, 5.83f)
                lineTo(24f, 24.35f)
                lineTo(4.02f, 13.75f)
                close()
                moveTo(4f, 16.57f)
                verticalLineToRelative(17.18f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineToRelative(-17.1f)
                lineTo(24.58f, 26.87f)
                curveToRelative(-0.36f, 0.2f, -0.8f, 0.2f, -1.17f, 0f)
                lineTo(4f, 16.57f)
                close()
            }
        }.build()
        return _Mail48!!
    }

@Suppress("ObjectPropertyName")
private var _Mail48: ImageVector? = null
