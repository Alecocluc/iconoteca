package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BotAdd20: ImageVector
    get() {
        if (_BotAdd20 != null) {
            return _BotAdd20!!
        }
        _BotAdd20 = ImageVector.Builder(
            name = "BotAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 9f)
                curveToRelative(0.14f, 0f, 0.27f, 0f, 0.4f, 0.02f)
                curveToRelative(0.07f, -0.17f, 0.1f, -0.34f, 0.1f, -0.52f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.3f, -0.22f, -0.5f, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-3f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4.84f)
                curveToRelative(0.9f, -0.63f, 1.98f, -1f, 3.16f, -1f)
                close()
                moveTo(7f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(-2f, 8f)
                curveToRelative(0f, -1.1f, 0.33f, -2.13f, 0.89f, -3f)
                horizontalLineTo(5.3f)
                curveToRelative(-1f, 0f, -1.81f, 0.81f, -1.81f, 1.81f)
                verticalLineToRelative(0.7f)
                curveToRelative(0.04f, 0.77f, 0.25f, 1.75f, 1.13f, 2.55f)
                curveToRelative(0.95f, 0.87f, 2.6f, 1.44f, 5.37f, 1.44f)
                horizontalLineToRelative(0.26f)
                arcTo(5.48f, 5.48f, 0f, false, true, 9f, 14.5f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _BotAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _BotAdd20: ImageVector? = null
