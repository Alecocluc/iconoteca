package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonVoice16: ImageVector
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
                moveTo(13.4f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.2f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, 0f, 7.47f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.89f, -0.46f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 0f, -6.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.21f, -0.67f)
                close()
                moveTo(5f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(5f, 8.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(2.67f, 9f, 2f, 9.67f, 2f, 10.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(3.14f, 0f, 5f, -2.03f, 5f, -4f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-9f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.44f, -1.43f, 3f, -4f, 3f)
                curveToRelative(-2.57f, 0f, -4f, -1.56f, -4f, -3f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(8.95f, -7.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.9f, 0.43f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 0f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, 0.43f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0f, -4.8f)
                close()
            }
        }.build()
        return _PersonVoice16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonVoice16: ImageVector? = null
