package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LearningApp24: ImageVector
    get() {
        if (_LearningApp24 != null) {
            return _LearningApp24!!
        }
        _LearningApp24 = ImageVector.Builder(
            name = "LearningApp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                horizontalLineTo(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6.81f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -8.19f, 8.19f)
                horizontalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.23f)
                curveToRelative(0.29f, 0.55f, 0.65f, 1.06f, 1.08f, 1.5f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 2f)
                close()
                moveTo(7f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(16f, 12.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-6.09f, -2.4f)
                lineToRelative(2.81f, 1.84f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.28f, 0.52f)
                curveToRelative(0f, 0.1f, -0.02f, 0.2f, -0.07f, 0.3f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.2f, 0.22f)
                lineToRelative(-2.8f, 1.92f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, -0.17f, 0.07f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, -0.4f, -0.02f)
                arcToRelative(0.69f, 0.69f, 0f, false, true, -0.18f, -0.13f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.18f, -0.44f)
                verticalLineToRelative(-3.76f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0.37f, -0.57f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, 0.55f, 0.05f)
                close()
            }
        }.build()
        return _LearningApp24!!
    }

@Suppress("ObjectPropertyName")
private var _LearningApp24: ImageVector? = null
