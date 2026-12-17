package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonLightbulb20: ImageVector
    get() {
        if (_PersonLightbulb20 != null) {
            return _PersonLightbulb20!!
        }
        _PersonLightbulb20 = ImageVector.Builder(
            name = "PersonLightbulb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(3f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.54f)
                curveToRelative(-0.18f, 0.3f, -0.32f, 0.65f, -0.41f, 1f)
                horizontalLineTo(5f)
                arcTo(1f, 1f, 0f, false, false, 4f, 13f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 10f, 17f)
                curveToRelative(0.91f, 0f, 1.76f, -0.1f, 2.52f, -0.3f)
                lineToRelative(0.2f, 0.99f)
                curveToRelative(-0.85f, 0.2f, -1.77f, 0.31f, -2.72f, 0.31f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                close()
                moveToRelative(15f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -1.3f, 2.47f)
                lineToRelative(-0.1f, 0.53f)
                horizontalLineToRelative(-3.2f)
                lineToRelative(-0.1f, -0.53f)
                arcTo(3f, 3f, 0f, true, true, 18f, 13f)
                close()
                moveToRelative(-4.4f, 4f)
                lineToRelative(0.24f, 1.2f)
                curveToRelative(0.1f, 0.46f, 0.5f, 0.8f, 0.98f, 0.8f)
                horizontalLineToRelative(0.36f)
                arcToRelative(1f, 1f, 0f, false, false, 0.98f, -0.8f)
                lineToRelative(0.24f, -1.2f)
                horizontalLineToRelative(-2.8f)
                close()
            }
        }.build()
        return _PersonLightbulb20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLightbulb20: ImageVector? = null
