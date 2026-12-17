package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AgentsAdd20: ImageVector
    get() {
        if (_AgentsAdd20 != null) {
            return _AgentsAdd20!!
        }
        _AgentsAdd20 = ImageVector.Builder(
            name = "AgentsAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-6f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.69f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.13f, -0.64f, 0.35f)
                lineTo(2.11f, 9.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.8f)
                lineToRelative(3.87f, 6.13f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, 1.84f, -0.28f)
                lineToRelative(3.4f, -12.76f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, 3.65f, -0.54f)
                lineToRelative(3.92f, 6.3f)
                curveToRelative(0.19f, 0.3f, 0.25f, 0.65f, 0.19f, 0.99f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.22f, -0.75f)
                lineToRelative(-3.74f, -6.01f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -1.84f, 0.27f)
                lineTo(8.78f, 16.5f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, -3.65f, 0.56f)
                lineToRelative(-3.86f, -6.13f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -1.86f)
                lineTo(5.2f, 2.82f)
                curveTo(5.53f, 2.3f, 6.09f, 2f, 6.69f, 2f)
                horizontalLineToRelative(2.8f)
                close()
                moveToRelative(6f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _AgentsAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _AgentsAdd20: ImageVector? = null
