package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.QuestionCircle20: ImageVector
    get() {
        if (_QuestionCircle20 != null) {
            return _QuestionCircle20!!
        }
        _QuestionCircle20 = ImageVector.Builder(
            name = "QuestionCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(0f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.65f, 4.38f)
                lineToRelative(-0.15f, 0.12f)
                lineToRelative(-0.22f, 0.17f)
                lineToRelative(-0.09f, 0.07f)
                lineToRelative(-0.16f, 0.15f)
                curveToRelative(-0.33f, 0.36f, -0.53f, 0.85f, -0.53f, 1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 1.16f, -2.62f)
                lineToRelative(0.25f, -0.19f)
                lineToRelative(0.12f, -0.1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10f, 6.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 5.5f)
                close()
            }
        }.build()
        return _QuestionCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle20: ImageVector? = null
