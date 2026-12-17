package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SportBaseball24: ImageVector
    get() {
        if (_SportBaseball24 != null) {
            return _SportBaseball24!!
        }
        _SportBaseball24 = ImageVector.Builder(
            name = "SportBaseball24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.93f, 16.7f)
                reflectiveCurveToRelative(-0.75f, 0.1f, -0.9f, -0.55f)
                curveToRelative(-0.1f, -0.4f, 0.14f, -0.8f, 0.54f, -0.9f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, 0.37f, -0.08f)
                arcToRelative(12.54f, 12.54f, 0f, false, true, 4.42f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.29f, 1.48f)
                arcToRelative(11.04f, 11.04f, 0f, false, false, -4.17f, -0.01f)
                close()
                moveToRelative(-0.9f, -8.8f)
                curveToRelative(0.15f, -0.65f, 0.9f, -0.55f, 0.9f, -0.55f)
                arcToRelative(6.35f, 6.35f, 0f, false, false, 1.19f, 0.17f)
                curveToRelative(0.76f, 0.05f, 1.82f, 0.05f, 2.98f, -0.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.3f, 1.47f)
                arcToRelative(12.54f, 12.54f, 0f, false, true, -4.8f, 0f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.55f, -0.92f)
                close()
                moveTo(12f, 22f)
                arcToRelative(9.97f, 9.97f, 0f, false, false, 10f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, 10f)
                close()
                moveTo(5.07f, 7.07f)
                curveToRelative(0.54f, 0.37f, 1.19f, 0.72f, 1.94f, 0.97f)
                arcTo(0.75f, 0.75f, 0f, true, false, 7.5f, 6.6f)
                arcToRelative(6.36f, 6.36f, 0f, false, true, -1.43f, -0.69f)
                arcToRelative(8.47f, 8.47f, 0f, false, true, 11.88f, 0f)
                curveToRelative(-0.4f, 0.27f, -0.89f, 0.51f, -1.43f, 0.7f)
                arcTo(0.75f, 0.75f, 0f, true, false, 17f, 8.03f)
                curveToRelative(0.75f, -0.25f, 1.4f, -0.6f, 1.94f, -0.97f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -0.03f, 9.9f)
                arcTo(7.9f, 7.9f, 0f, false, false, 17f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.48f, 1.42f)
                curveToRelative(0.53f, 0.18f, 1f, 0.42f, 1.4f, 0.68f)
                arcToRelative(8.47f, 8.47f, 0f, false, true, -11.82f, 0f)
                curveToRelative(0.4f, -0.26f, 0.87f, -0.5f, 1.4f, -0.68f)
                arcTo(0.75f, 0.75f, 0f, true, false, 7f, 16.01f)
                curveToRelative(-0.74f, 0.25f, -1.38f, 0.6f, -1.91f, 0.95f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -0.03f, -9.89f)
                close()
            }
        }.build()
        return _SportBaseball24!!
    }

@Suppress("ObjectPropertyName")
private var _SportBaseball24: ImageVector? = null
