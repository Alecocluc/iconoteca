package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SportCricketBat16: ImageVector
    get() {
        if (_SportCricketBat16 != null) {
            return _SportCricketBat16!!
        }
        _SportCricketBat16 = ImageVector.Builder(
            name = "SportCricketBat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.74f, 1.45f)
                arcToRelative(2f, 2f, 0f, false, true, 2.81f, 2.81f)
                lineToRelative(-0.14f, 0.15f)
                lineToRelative(-2.97f, 2.98f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 8.45f)
                verticalLineTo(8.69f)
                curveToRelative(-0.05f, 0.4f, -0.22f, 0.78f, -0.51f, 1.06f)
                lineTo(5.76f, 14.5f)
                curveToRelative(-0.69f, 0.68f, -1.8f, 0.68f, -2.48f, 0f)
                lineToRelative(-1.77f, -1.77f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.47f)
                lineTo(6.25f, 5.5f)
                curveToRelative(0.33f, -0.33f, 0.77f, -0.51f, 1.23f, -0.51f)
                horizontalLineToRelative(0.07f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineToRelative(2.98f, -2.97f)
                lineToRelative(0.15f, -0.14f)
                close()
                moveTo(8.9f, 5.6f)
                curveToRelative(-0.4f, 0.26f, -0.87f, 0.4f, -1.35f, 0.4f)
                horizontalLineToRelative(-0.07f)
                curveToRelative(-0.2f, 0f, -0.38f, 0.08f, -0.53f, 0.22f)
                lineToRelative(-4.73f, 4.73f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(1.77f, 1.77f)
                curveToRelative(0.29f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(4.73f, -4.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.22f, -0.53f)
                verticalLineToRelative(-0.07f)
                curveToRelative(0f, -0.48f, 0.14f, -0.95f, 0.4f, -1.35f)
                lineTo(8.9f, 5.6f)
                close()
                moveToRelative(4.8f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.33f, -0.08f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-2.64f, 2.65f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -0.07f, -1.34f)
                close()
            }
        }.build()
        return _SportCricketBat16!!
    }

@Suppress("ObjectPropertyName")
private var _SportCricketBat16: ImageVector? = null
