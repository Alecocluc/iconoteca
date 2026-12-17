package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AgentsAdd16: ImageVector
    get() {
        if (_AgentsAdd16 != null) {
            return _AgentsAdd16!!
        }
        _AgentsAdd16 = ImageVector.Builder(
            name = "AgentsAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(8.44f, 2f)
                curveToRelative(-0.17f, 0.22f, -0.3f, 0.47f, -0.38f, 0.75f)
                lineToRelative(-3.04f, 9.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.96f, 0.3f)
                lineToRelative(0.22f, -0.7f)
                curveToRelative(0.13f, 0.5f, 0.33f, 0.97f, 0.6f, 1.4f)
                curveToRelative(-0.27f, 0.38f, -0.7f, 0.63f, -1.19f, 0.65f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.1f, -1.25f)
                lineToRelative(-2.3f, -4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.5f)
                lineToRelative(2.6f, -4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.1f, 2f)
                horizontalLineToRelative(3.33f)
                close()
                moveToRelative(3.06f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(10f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-1.11f, -6f)
                curveToRelative(0.86f, 0.02f, 1.66f, 0.5f, 2.1f, 1.25f)
                lineToRelative(1.3f, 2.25f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -3.27f, -0.41f)
                lineToRelative(0.45f, -1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.95f, -0.3f)
                lineToRelative(-0.66f, 2.08f)
                curveToRelative(-0.5f, 0.21f, -0.96f, 0.5f, -1.37f, 0.83f)
                lineToRelative(1.02f, -3.21f)
                curveToRelative(0.2f, -0.6f, 0.75f, -1.03f, 1.38f, -1.05f)
                close()
            }
        }.build()
        return _AgentsAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _AgentsAdd16: ImageVector? = null
