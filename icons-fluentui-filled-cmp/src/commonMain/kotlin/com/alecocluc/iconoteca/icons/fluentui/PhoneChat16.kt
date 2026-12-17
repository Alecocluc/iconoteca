package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneChat16: ImageVector
    get() {
        if (_PhoneChat16 != null) {
            return _PhoneChat16!!
        }
        _PhoneChat16 = ImageVector.Builder(
            name = "PhoneChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2.75f)
                curveTo(4f, 1.78f, 4.78f, 1f, 5.75f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.27f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.51f, 7.75f)
                lineTo(6.12f, 15f)
                horizontalLineToRelative(-0.37f)
                curveTo(4.78f, 15f, 4f, 14.22f, 4f, 13.25f)
                verticalLineTo(2.75f)
                close()
                moveTo(11.5f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3.94f, -2.32f)
                lineToRelative(-0.54f, 1.8f)
                curveToRelative(-0.1f, 0.3f, 0.2f, 0.6f, 0.5f, 0.5f)
                lineToRelative(1.8f, -0.54f)
                curveToRelative(0.64f, 0.36f, 1.39f, 0.56f, 2.18f, 0.56f)
                close()
                moveTo(9f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _PhoneChat16!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneChat16: ImageVector? = null
