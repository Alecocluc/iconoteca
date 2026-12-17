package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail20: ImageVector
    get() {
        if (_Mail20 != null) {
            return _Mail20!!
        }
        _Mail20 = ImageVector.Builder(
            name = "Mail20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 7.37f)
                verticalLineToRelative(7.13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineTo(18f, 7.37f)
                close()
                moveTo(15.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.48f, 2.22f)
                lineTo(10f, 10.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _Mail20!!
    }

@Suppress("ObjectPropertyName")
private var _Mail20: ImageVector? = null
