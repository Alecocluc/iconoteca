package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextEffects20: ImageVector
    get() {
        if (_TextEffects20 != null) {
            return _TextEffects20!!
        }
        _TextEffects20 = ImageVector.Builder(
            name = "TextEffects20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.62f, 4.1f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.24f, 0f)
                lineToRelative(-3.02f, 7.46f)
                lineToRelative(-0.03f, 0.07f)
                lineToRelative(-1.2f, 2.96f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.24f, 1.32f)
                lineTo(8.14f, 14f)
                horizontalLineToRelative(3.72f)
                lineToRelative(0.77f, 1.9f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.24f, -1.3f)
                lineToRelative(-1.2f, -2.97f)
                arcToRelative(1.73f, 1.73f, 0f, false, false, -0.03f, -0.07f)
                lineToRelative(-3.02f, -7.47f)
                close()
                moveToRelative(-1.18f, 6.4f)
                lineTo(10f, 9.41f)
                lineToRelative(-0.44f, 1.09f)
                horizontalLineToRelative(0.88f)
                close()
                moveToRelative(0.26f, -6.03f)
                lineToRelative(3.03f, 7.48f)
                verticalLineToRelative(0.03f)
                lineToRelative(1.22f, 2.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.56f)
                lineTo(12.54f, 13f)
                horizontalLineTo(7.47f)
                lineToRelative(-1.02f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.56f)
                lineToRelative(1.21f, -2.99f)
                lineToRelative(0.02f, -0.03f)
                lineTo(9.3f, 4.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.39f, 0f)
                close()
                moveToRelative(1.22f, 7.03f)
                horizontalLineTo(8.08f)
                lineTo(10f, 6.75f)
                lineToRelative(1.92f, 4.75f)
                close()
            }
        }.build()
        return _TextEffects20!!
    }

@Suppress("ObjectPropertyName")
private var _TextEffects20: ImageVector? = null
