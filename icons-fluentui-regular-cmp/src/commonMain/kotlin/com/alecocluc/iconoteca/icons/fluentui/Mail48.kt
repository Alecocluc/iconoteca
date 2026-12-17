package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mail48: ImageVector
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
                moveTo(10.25f, 8f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineToRelative(-19.5f)
                curveTo(44f, 10.8f, 41.2f, 8f, 37.75f, 8f)
                horizontalLineToRelative(-27.5f)
                close()
                moveTo(6.5f, 14.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(0.89f)
                lineTo(24f, 24.35f)
                lineTo(6.5f, 15.06f)
                verticalLineToRelative(-0.81f)
                close()
                moveToRelative(0f, 3.64f)
                lineToRelative(16.91f, 8.98f)
                curveToRelative(0.37f, 0.2f, 0.8f, 0.2f, 1.17f, 0f)
                lineToRelative(16.92f, -8.9f)
                verticalLineToRelative(15.78f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(17.89f)
                close()
            }
        }.build()
        return _Mail48!!
    }

@Suppress("ObjectPropertyName")
private var _Mail48: ImageVector? = null
