package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mail20: ImageVector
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
                moveTo(15.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                close()
                moveTo(17f, 7.96f)
                lineToRelative(-6.75f, 3.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 7.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7.96f)
                close()
                moveTo(15.5f, 5f)
                horizontalLineToRelative(-11f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                lineToRelative(7f, -4.12f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _Mail20!!
    }

@Suppress("ObjectPropertyName")
private var _Mail20: ImageVector? = null
