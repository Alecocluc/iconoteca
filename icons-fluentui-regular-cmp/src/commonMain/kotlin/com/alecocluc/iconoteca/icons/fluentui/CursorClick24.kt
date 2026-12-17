package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CursorClick24: ImageVector
    get() {
        if (_CursorClick24 != null) {
            return _CursorClick24!!
        }
        _CursorClick24 = ImageVector.Builder(
            name = "CursorClick24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(4.47f, 3.97f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(4.47f, 5.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(9.56f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.75f, -1.75f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(2.5f, 8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(8.18f, -0.26f)
                arcToRelative(1.32f, 1.32f, 0f, false, false, -2.18f, 1f)
                verticalLineToRelative(11.27f)
                curveToRelative(0f, 1.21f, 1.5f, 1.78f, 2.3f, 0.88f)
                lineToRelative(2.62f, -2.92f)
                curveToRelative(0.27f, -0.31f, 0.66f, -0.5f, 1.07f, -0.5f)
                lineToRelative(3.84f, -0.16f)
                arcToRelative(1.32f, 1.32f, 0f, false, false, 0.8f, -2.32f)
                lineToRelative(-8.45f, -7.25f)
                close()
                moveTo(10f, 20.29f)
                verticalLineTo(9.89f)
                lineToRelative(7.81f, 6.69f)
                lineToRelative(-3.38f, 0.13f)
                curveToRelative(-0.82f, 0.03f, -1.59f, 0.4f, -2.13f, 1f)
                lineTo(10f, 20.3f)
                close()
            }
        }.build()
        return _CursorClick24!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick24: ImageVector? = null
