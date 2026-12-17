package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Thinking20: ImageVector
    get() {
        if (_Thinking20 != null) {
            return _Thinking20!!
        }
        _Thinking20 = ImageVector.Builder(
            name = "Thinking20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(3.55f, 3.55f, 0f, false, false, -3.52f, 2.1f)
                curveToRelative(-0.33f, 0.7f, -0.43f, 1.44f, -0.46f, 1.92f)
                curveToRelative(-0.65f, 0.05f, -1.31f, 0.2f, -1.86f, 0.56f)
                curveTo(3.44f, 7.06f, 3f, 7.85f, 3f, 9f)
                reflectiveCurveToRelative(0.44f, 1.94f, 1.16f, 2.42f)
                curveToRelative(0.68f, 0.45f, 1.55f, 0.58f, 2.34f, 0.58f)
                horizontalLineToRelative(7f)
                curveToRelative(0.78f, 0f, 1.65f, -0.11f, 2.34f, -0.56f)
                curveTo(16.56f, 10.97f, 17f, 10.17f, 17f, 9f)
                curveToRelative(0f, -1.15f, -0.44f, -1.94f, -1.16f, -2.42f)
                arcToRelative(3.84f, 3.84f, 0f, false, false, -1.86f, -0.56f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, -0.46f, -1.92f)
                arcTo(3.56f, 3.56f, 0f, false, false, 10f, 2f)
                close()
                moveTo(7f, 6.5f)
                curveToRelative(0f, -0.24f, 0f, -1.15f, 0.4f, -1.98f)
                curveToRelative(0.18f, -0.4f, 0.46f, -0.78f, 0.86f, -1.05f)
                arcTo(3f, 3f, 0f, false, true, 10f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 1.74f, 0.47f)
                curveToRelative(0.4f, 0.27f, 0.68f, 0.65f, 0.87f, 1.05f)
                curveToRelative(0.39f, 0.83f, 0.39f, 1.74f, 0.39f, 1.98f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                curveToRelative(0.71f, 0f, 1.34f, 0.12f, 1.79f, 0.42f)
                curveToRelative(0.4f, 0.27f, 0.71f, 0.73f, 0.71f, 1.58f)
                curveToRelative(0f, 0.89f, -0.31f, 1.34f, -0.71f, 1.6f)
                curveToRelative(-0.44f, 0.3f, -1.07f, 0.4f, -1.79f, 0.4f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.71f, 0f, -1.34f, -0.12f, -1.79f, -0.42f)
                curveTo(4.31f, 10.31f, 4f, 9.85f, 4f, 9f)
                curveToRelative(0f, -0.85f, 0.3f, -1.31f, 0.71f, -1.58f)
                curveTo(5.16f, 7.12f, 5.8f, 7f, 6.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
                moveTo(8f, 17f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-4.5f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _Thinking20!!
    }

@Suppress("ObjectPropertyName")
private var _Thinking20: ImageVector? = null
