package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AgentsAdd16: ImageVector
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
                moveToRelative(-4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.25f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.5f)
                lineToRelative(2.5f, 4.34f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, 1.5f, -0.17f)
                lineToRelative(0.14f, -0.41f)
                curveToRelative(0.13f, 0.44f, 0.3f, 0.87f, 0.54f, 1.26f)
                arcToRelative(1.83f, 1.83f, 0f, false, true, -3.04f, -0.18f)
                lineTo(1.2f, 8.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.5f)
                lineToRelative(2.6f, -4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.1f, 2f)
                horizontalLineToRelative(2.4f)
                close()
                moveToRelative(4f, 6f)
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
                moveToRelative(-0.79f, -6f)
                curveToRelative(0.65f, 0f, 1.25f, 0.35f, 1.58f, 0.91f)
                lineToRelative(1.5f, 2.59f)
                curveToRelative(-0.45f, -0.2f, -0.92f, -0.35f, -1.4f, -0.43f)
                lineToRelative(-0.97f, -1.66f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, -1.5f, 0.17f)
                lineToRelative(-0.59f, 1.86f)
                curveToRelative(-0.47f, 0.2f, -0.9f, 0.47f, -1.3f, 0.79f)
                lineToRelative(0.94f, -2.95f)
                curveTo(9.2f, 2.52f, 9.9f, 2f, 10.7f, 2f)
                close()
            }
        }.build()
        return _AgentsAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _AgentsAdd16: ImageVector? = null
