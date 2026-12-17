package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vote24: ImageVector
    get() {
        if (_Vote24 != null) {
            return _Vote24!!
        }
        _Vote24 = ImageVector.Builder(
            name = "Vote24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 15.5f)
                horizontalLineToRelative(-17f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(1.44f, -1.03f)
                lineToRelative(0.03f, 0.06f)
                lineToRelative(0.02f, 0.1f)
                verticalLineTo(21.25f)
                curveToRelative(0f, 0.38f, -0.27f, 0.7f, -0.64f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(14.7f)
                lineToRelative(0.01f, -0.09f)
                lineToRelative(0.05f, -0.15f)
                lineToRelative(2.76f, -6.02f)
                curveToRelative(0.1f, -0.23f, 0.32f, -0.4f, 0.57f, -0.43f)
                horizontalLineToRelative(2.65f)
                lineToRelative(-0.79f, 1.36f)
                lineToRelative(-0.07f, 0.13f)
                horizontalLineToRelative(-1.2f)
                lineTo(3.92f, 14f)
                horizontalLineToRelative(16.15f)
                lineToRelative(-2.03f, -4.35f)
                lineToRelative(0.87f, -1.5f)
                curveToRelative(0.06f, 0.06f, 0.12f, 0.12f, 0.17f, 0.2f)
                lineToRelative(0.05f, 0.09f)
                lineToRelative(2.81f, 6.03f)
                close()
                moveTo(13.37f, 2.06f)
                lineToRelative(0.09f, 0.04f)
                lineToRelative(5.18f, 3f)
                curveToRelative(0.33f, 0.2f, 0.46f, 0.6f, 0.32f, 0.94f)
                lineToRelative(-0.04f, 0.09f)
                lineToRelative(-2.8f, 4.87f)
                horizontalLineToRelative(1.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(8.57f)
                lineToRelative(-0.18f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.32f, -0.94f)
                lineToRelative(0.05f, -0.09f)
                lineToRelative(4.31f, -7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.94f, -0.31f)
                close()
                moveToRelative(-0.01f, 1.72f)
                lineToRelative(-3.57f, 6.2f)
                lineTo(11.57f, 11f)
                horizontalLineToRelative(2.81f)
                lineToRelative(2.87f, -4.97f)
                lineToRelative(-3.9f, -2.25f)
                close()
            }
        }.build()
        return _Vote24!!
    }

@Suppress("ObjectPropertyName")
private var _Vote24: ImageVector? = null
