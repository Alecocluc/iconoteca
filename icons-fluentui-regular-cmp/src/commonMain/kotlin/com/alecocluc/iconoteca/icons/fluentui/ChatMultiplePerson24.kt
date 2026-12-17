package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiplePerson24: ImageVector
    get() {
        if (_ChatMultiplePerson24 != null) {
            return _ChatMultiplePerson24!!
        }
        _ChatMultiplePerson24 = ImageVector.Builder(
            name = "ChatMultiplePerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.01f, 6.41f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 4.35f, 10.26f)
                lineToRelative(0.67f, 2.8f)
                curveToRelative(0.2f, 0.9f, -0.58f, 1.7f, -1.47f, 1.5f)
                curveToRelative(-0.72f, -0.15f, -1.87f, -0.39f, -2.91f, -0.63f)
                arcTo(7.48f, 7.48f, 0f, false, true, 9.46f, 19f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.72f, 0f, 1.42f, -0.09f, 2.08f, -0.26f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 5.6f, 0.14f)
                lineToRelative(0.23f, -0.13f)
                lineToRelative(0.27f, 0.07f)
                curveToRelative(0.92f, 0.22f, 1.96f, 0.44f, 2.74f, 0.6f)
                lineToRelative(-0.64f, -2.64f)
                lineToRelative(-0.07f, -0.28f)
                lineToRelative(0.13f, -0.25f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -2.09f, -7.8f)
                arcToRelative(8.45f, 8.45f, 0f, false, false, -0.8f, -2.04f)
                close()
                moveTo(9.56f, 3f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -3.09f, 14.34f)
                lineToRelative(-2.93f, 0.7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.5f, -1.53f)
                lineToRelative(0.72f, -2.84f)
                arcTo(7.5f, 7.5f, 0f, false, true, 9.56f, 3f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(6f, 6f, 0f, false, false, -5.33f, 8.75f)
                lineToRelative(0.13f, 0.25f)
                lineToRelative(-0.07f, 0.28f)
                lineToRelative(-0.7f, 2.7f)
                lineToRelative(2.8f, -0.66f)
                lineToRelative(0.26f, -0.07f)
                lineToRelative(0.24f, 0.13f)
                arcTo(6f, 6f, 0f, true, false, 9.56f, 4.5f)
                close()
                moveTo(11.5f, 11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveTo(13f, 14f, 11.5f, 15f, 9.5f, 15f)
                reflectiveCurveTo(6f, 14f, 6f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-2f, -5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _ChatMultiplePerson24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiplePerson24: ImageVector? = null
