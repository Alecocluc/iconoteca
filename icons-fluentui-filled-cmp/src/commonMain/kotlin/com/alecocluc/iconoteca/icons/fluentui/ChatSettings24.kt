package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatSettings24: ImageVector
    get() {
        if (_ChatSettings24 != null) {
            return _ChatSettings24!!
        }
        _ChatSettings24 = ImageVector.Builder(
            name = "ChatSettings24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.97f, 10.78f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.19f, 9.19f)
                arcToRelative(10.14f, 10.14f, 0f, false, true, -5.42f, -1.11f)
                lineToRelative(-4.3f, 1.12f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -1.03f, -1.04f)
                lineToRelative(1.11f, -4.29f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(2.28f, 11.98f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 2.5f)
                lineToRelative(-0.59f, 0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, 1.8f)
                lineToRelative(0.55f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 2.51f)
                lineToRelative(-0.19f, 0.64f)
                curveToRelative(0.44f, 0.38f, 0.94f, 0.7f, 1.49f, 0.92f)
                lineToRelative(0.49f, -0.52f)
                arcToRelative(2f, 2f, 0f, false, true, 2.9f, 0f)
                lineToRelative(0.5f, 0.52f)
                arcToRelative(5.28f, 5.28f, 0f, false, false, 1.48f, -0.91f)
                lineToRelative(-0.2f, -0.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.5f)
                lineToRelative(0.59f, -0.14f)
                arcToRelative(5.72f, 5.72f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-0.55f, -0.13f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -2.51f)
                lineToRelative(0.19f, -0.63f)
                curveToRelative(-0.44f, -0.4f, -0.94f, -0.7f, -1.49f, -0.93f)
                lineToRelative(-0.49f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, true, -2.9f, 0f)
                lineToRelative(-0.5f, -0.52f)
                curveToRelative(-0.54f, 0.22f, -1.04f, 0.53f, -1.48f, 0.9f)
                lineToRelative(0.2f, 0.7f)
                close()
                moveTo(17.5f, 16f)
                curveToRelative(0.8f, 0f, 1.45f, 0.67f, 1.45f, 1.5f)
                reflectiveCurveTo(18.3f, 19f, 17.5f, 19f)
                curveToRelative(-0.8f, 0f, -1.45f, -0.67f, -1.45f, -1.5f)
                reflectiveCurveTo(16.7f, 16f, 17.5f, 16f)
                close()
            }
        }.build()
        return _ChatSettings24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatSettings24: ImageVector? = null
