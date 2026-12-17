package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LearningApp16: ImageVector
    get() {
        if (_LearningApp16 != null) {
            return _LearningApp16!!
        }
        _LearningApp16 = ImageVector.Builder(
            name = "LearningApp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.26f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.66f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(2.2f)
                curveToRelative(-0.08f, -0.33f, -0.15f, -0.66f, -0.18f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.02f)
                curveToRelative(0.34f, 0.03f, 0.68f, 0.1f, 1f, 0.19f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveTo(6f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                close()
                moveToRelative(10f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(10f, 13f)
                curveToRelative(0f, 0.38f, 0.42f, 0.62f, 0.76f, 0.42f)
                lineToRelative(2.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.85f)
                lineToRelative(-2.5f, -1.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 10f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _LearningApp16!!
    }

@Suppress("ObjectPropertyName")
private var _LearningApp16: ImageVector? = null
