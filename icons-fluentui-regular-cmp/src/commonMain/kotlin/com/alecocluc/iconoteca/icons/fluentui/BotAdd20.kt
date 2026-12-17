package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BotAdd20: ImageVector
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
                moveTo(12f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(3.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-3f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4.84f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, 3.57f, -0.98f)
                curveToRelative(0.06f, -0.17f, 0.09f, -0.34f, 0.09f, -0.52f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(6.5f, 4f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2f, 7.5f)
                horizontalLineToRelative(1.39f)
                curveToRelative(-0.2f, 0.31f, -0.38f, 0.65f, -0.52f, 1f)
                horizontalLineTo(5.31f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.81f, 0.81f)
                verticalLineToRelative(0.44f)
                curveToRelative(0f, 0.69f, 0.13f, 1.46f, 0.8f, 2.07f)
                curveToRelative(0.65f, 0.6f, 1.9f, 1.12f, 4.3f, 1.18f)
                curveToRelative(0.18f, 0.35f, 0.4f, 0.69f, 0.66f, 1f)
                horizontalLineToRelative(-0.51f)
                curveToRelative(-2.62f, -0.04f, -4.2f, -0.6f, -5.12f, -1.44f)
                arcTo(3.52f, 3.52f, 0f, false, true, 3.5f, 14f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-0.69f)
                curveToRelative(0f, -1f, 0.81f, -1.8f, 1.8f, -1.8f)
                horizontalLineToRelative(3.2f)
                verticalLineToRelative(-0.01f)
                close()
                moveToRelative(10.5f, 3f)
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
