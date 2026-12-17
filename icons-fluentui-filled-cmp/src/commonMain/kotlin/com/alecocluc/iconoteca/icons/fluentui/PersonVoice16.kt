package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonVoice16: ImageVector
    get() {
        if (_PersonVoice16 != null) {
            return _PersonVoice16!!
        }
        _PersonVoice16 = ImageVector.Builder(
            name = "PersonVoice16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.08f, 1.27f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.89f, 0.46f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, 0f, 6.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.89f, 0.46f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, 0f, -7.46f)
                close()
                moveTo(7f, 2f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(4.28f, 0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, 0.23f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 0f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.9f, -0.43f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, 0f, -3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.23f, -0.66f)
                close()
                moveTo(12f, 10.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(2.67f, 9f, 2f, 9.67f, 2f, 10.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(3.14f, 0f, 5f, -2.03f, 5f, -4f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _PersonVoice16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonVoice16: ImageVector? = null
