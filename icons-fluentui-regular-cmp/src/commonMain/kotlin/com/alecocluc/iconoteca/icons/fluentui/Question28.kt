package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Question28: ImageVector
    get() {
        if (_Question28 != null) {
            return _Question28!!
        }
        _Question28 = ImageVector.Builder(
            name = "Question28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                curveToRelative(0f, 1.38f, -0.3f, 2.23f, -0.7f, 2.84f)
                arcToRelative(6.53f, 6.53f, 0f, false, true, -1.63f, 1.56f)
                lineToRelative(-0.03f, 0.03f)
                curveToRelative(-0.64f, 0.48f, -1.38f, 1.05f, -1.95f, 1.9f)
                curveToRelative(-0.58f, 0.9f, -0.94f, 2.05f, -0.94f, 3.67f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(20f)
                curveToRelative(0f, -1.38f, 0.3f, -2.23f, 0.7f, -2.84f)
                curveToRelative(0.4f, -0.63f, 0.96f, -1.05f, 1.63f, -1.56f)
                lineToRelative(0.03f, -0.03f)
                arcToRelative(7.82f, 7.82f, 0f, false, false, 1.95f, -1.9f)
                curveToRelative(0.58f, -0.9f, 0.94f, -2.05f, 0.94f, -3.67f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveToRelative(0f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Question28!!
    }

@Suppress("ObjectPropertyName")
private var _Question28: ImageVector? = null
