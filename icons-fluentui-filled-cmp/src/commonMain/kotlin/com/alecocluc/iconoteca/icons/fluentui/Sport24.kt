package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sport24: ImageVector
    get() {
        if (_Sport24 != null) {
            return _Sport24!!
        }
        _Sport24 = ImageVector.Builder(
            name = "Sport24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.16f, 4.9f)
                arcToRelative(8f, 8f, 0f, false, true, 1.04f, 1.6f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.8f, 1.15f)
                lineToRelative(2.76f, -2.75f)
                close()
                moveTo(19.1f, 3.84f)
                lineToRelative(-2.75f, 2.75f)
                arcTo(2.74f, 2.74f, 0f, false, true, 17.5f, 2.8f)
                curveToRelative(0.57f, 0.28f, 1.11f, 0.63f, 1.6f, 1.04f)
                close()
                moveTo(22f, 10f)
                curveToRelative(0f, -0.62f, -0.07f, -1.21f, -0.2f, -1.79f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, -5.48f, 0.53f)
                lineToRelative(-0.76f, 0.76f)
                lineToRelative(5.03f, 5.03f)
                arcTo(7.96f, 7.96f, 0f, false, false, 22f, 10f)
                close()
                moveToRelative(-7.5f, -4.75f)
                curveToRelative(0f, -1.2f, 0.5f, -2.28f, 1.29f, -3.05f)
                arcToRelative(8.03f, 8.03f, 0f, false, false, -6.32f, 1.2f)
                lineToRelative(5.03f, 5.04f)
                lineToRelative(0.76f, -0.76f)
                arcToRelative(4.23f, 4.23f, 0f, false, true, -0.76f, -2.43f)
                close()
                moveToRelative(0f, 5.31f)
                lineToRelative(5.13f, 5.13f)
                arcTo(7.99f, 7.99f, 0f, false, true, 16f, 17.75f)
                curveToRelative(0f, -2.42f, -0.88f, -4.64f, -2.35f, -6.34f)
                lineToRelative(0.85f, -0.85f)
                close()
                moveToRelative(-1.9f, -0.21f)
                arcTo(9.71f, 9.71f, 0f, false, false, 6.24f, 8f)
                arcToRelative(7.99f, 7.99f, 0f, false, true, 2.06f, -3.63f)
                lineToRelative(5.13f, 5.13f)
                lineToRelative(-0.85f, 0.85f)
                close()
                moveTo(4.24f, 9f)
                curveTo(3.01f, 9f, 2f, 10f, 2f, 11.25f)
                verticalLineToRelative(2f)
                arcTo(8.75f, 8.75f, 0f, false, false, 10.75f, 22f)
                horizontalLineToRelative(2f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-2f)
                arcTo(8.75f, 8.75f, 0f, false, false, 6.25f, 9f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(2.47f, 4.72f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _Sport24!!
    }

@Suppress("ObjectPropertyName")
private var _Sport24: ImageVector? = null
