package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LearningApp20: ImageVector
    get() {
        if (_LearningApp20 != null) {
            return _LearningApp20!!
        }
        _LearningApp20 = ImageVector.Builder(
            name = "LearningApp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.26f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.66f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(4.2f)
                arcTo(5.5f, 5.5f, 0f, false, true, 16f, 9.2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0.75f, 2.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.98f, -1.97f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, -0.45f, -0.03f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.15f, 0.1f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, -0.14f, 0.36f)
                verticalLineToRelative(3.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.14f, 0.35f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, 0.48f, 0.13f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, 0.13f, -0.06f)
                lineToRelative(2.3f, -1.57f)
                curveToRelative(0.06f, -0.04f, 0.12f, -0.1f, 0.16f, -0.18f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, 0f, -0.49f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.17f, -0.18f)
                lineToRelative(-2.3f, -1.5f)
                close()
            }
        }.build()
        return _LearningApp20!!
    }

@Suppress("ObjectPropertyName")
private var _LearningApp20: ImageVector? = null
