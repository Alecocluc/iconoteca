package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneChat20: ImageVector
    get() {
        if (_PhoneChat20 != null) {
            return _PhoneChat20!!
        }
        _PhoneChat20 = ImageVector.Builder(
            name = "PhoneChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                curveTo(5.67f, 2f, 5f, 2.67f, 5f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.62f)
                lineToRelative(0.37f, -1.23f)
                arcTo(5.48f, 5.48f, 0f, false, true, 15f, 9.02f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(8f, 17f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3.94f, -2.32f)
                lineToRelative(-0.54f, 1.8f)
                curveToRelative(-0.1f, 0.3f, 0.2f, 0.6f, 0.5f, 0.5f)
                lineToRelative(1.8f, -0.54f)
                curveToRelative(0.64f, 0.36f, 1.39f, 0.56f, 2.18f, 0.56f)
                close()
                moveTo(12f, 13.5f)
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
        return _PhoneChat20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneChat20: ImageVector? = null
