package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dumbbell20: ImageVector
    get() {
        if (_Dumbbell20 != null) {
            return _Dumbbell20!!
        }
        _Dumbbell20 = ImageVector.Builder(
            name = "Dumbbell20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.33f, 3.13f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -3f, 0.22f)
                arcTo(2.4f, 2.4f, 0f, false, false, 9.2f, 7.43f)
                lineToRelative(1.02f, 1f)
                lineToRelative(-1.07f, 1.08f)
                lineToRelative(1.36f, 1.36f)
                lineToRelative(1.07f, -1.07f)
                lineToRelative(1.01f, 1.02f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 4.08f, -2.13f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, 0.23f, -3f)
                lineToRelative(-0.6f, -0.6f)
                lineToRelative(0.52f, -0.52f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, -1.37f, -1.37f)
                lineToRelative(-0.52f, 0.52f)
                lineToRelative(-0.6f, -0.6f)
                close()
                moveToRelative(0.27f, 3.54f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.71f)
                lineToRelative(-1.28f, -1.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.71f)
                lineToRelative(1.28f, 1.27f)
                close()
                moveTo(4.02f, 9.2f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 3.4f, 0f)
                lineToRelative(3.4f, 3.4f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -2.13f, 4.07f)
                arcToRelative(1.98f, 1.98f, 0f, false, true, -3f, 0.23f)
                lineToRelative(-0.6f, -0.6f)
                lineToRelative(-0.54f, 0.53f)
                arcToRelative(0.97f, 0.97f, 0f, true, true, -1.36f, -1.36f)
                lineToRelative(0.54f, -0.54f)
                lineToRelative(-0.6f, -0.6f)
                arcToRelative(1.98f, 1.98f, 0f, false, true, 0.22f, -3f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 0.67f, -2.13f)
                close()
                moveToRelative(2.94f, 5.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineTo(5.7f, 13.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.27f, 1.28f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _Dumbbell20!!
    }

@Suppress("ObjectPropertyName")
private var _Dumbbell20: ImageVector? = null
