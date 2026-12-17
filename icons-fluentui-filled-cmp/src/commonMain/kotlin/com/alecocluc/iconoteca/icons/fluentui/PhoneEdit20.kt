package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneEdit20: ImageVector
    get() {
        if (_PhoneEdit20 != null) {
            return _PhoneEdit20!!
        }
        _PhoneEdit20 = ImageVector.Builder(
            name = "PhoneEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.8f, 1.55f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
                moveToRelative(-5.53f, 4.12f)
                lineToRelative(3.62f, -3.62f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.5f, 2f)
                horizontalLineToRelative(-7f)
                curveTo(5.67f, 2f, 5f, 2.67f, 5f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9.06f)
                lineToRelative(-0.67f, 0.67f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.84f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, -2.3f, -2.29f)
                lineToRelative(0.38f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                close()
                moveTo(9f, 14f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _PhoneEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEdit20: ImageVector? = null
