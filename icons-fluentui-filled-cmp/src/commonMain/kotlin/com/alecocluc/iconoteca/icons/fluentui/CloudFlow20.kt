package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudFlow20: ImageVector
    get() {
        if (_CloudFlow20 != null) {
            return _CloudFlow20!!
        }
        _CloudFlow20 = ImageVector.Builder(
            name = "CloudFlow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 9.76f)
                arcTo(2.99f, 2.99f, 0f, false, false, 13.17f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.32f, 1.7f)
                lineToRelative(-0.1f, 0.3f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 9.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, true, 3.28f, -3.37f)
                horizontalLineToRelative(0.07f)
                curveTo(5.6f, 3.9f, 7.18f, 2f, 10f, 2f)
                close()
                moveToRelative(6f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, -2f, -2f)
                horizontalLineToRelative(-0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.42f, 1.03f)
                lineToRelative(-0.55f, 1.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.34f)
                horizontalLineTo(9.73f)
                arcToRelative(2f, 2f, 0f, true, false, 0.27f, 1f)
                horizontalLineToRelative(0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.42f, -1.03f)
                lineToRelative(0.55f, -1.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.34f)
                horizontalLineToRelative(1.05f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-7f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _CloudFlow20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFlow20: ImageVector? = null
