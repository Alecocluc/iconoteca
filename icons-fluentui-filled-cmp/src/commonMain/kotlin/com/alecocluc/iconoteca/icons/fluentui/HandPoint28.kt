package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandPoint28: ImageVector
    get() {
        if (_HandPoint28 != null) {
            return _HandPoint28!!
        }
        _HandPoint28 = ImageVector.Builder(
            name = "HandPoint28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8.09f)
                lineToRelative(-1.14f, -0.52f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -6.6f, 1.63f)
                curveToRelative(-0.5f, 0.65f, -0.23f, 1.57f, 0.49f, 1.88f)
                curveToRelative(7.2f, 3.12f, 9.07f, 5.92f, 9.82f, 7.94f)
                arcToRelative(2.9f, 2.9f, 0f, false, false, 3.09f, 1.95f)
                lineToRelative(5.5f, -0.78f)
                curveToRelative(1.1f, -0.16f, 2f, -0.97f, 2.27f, -2.05f)
                lineToRelative(1.4f, -5.48f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -4.92f, -7.12f)
                lineTo(16f, 10.08f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _HandPoint28!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint28: ImageVector? = null
