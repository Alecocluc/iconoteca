package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandLeft20: ImageVector
    get() {
        if (_HandLeft20 != null) {
            return _HandLeft20!!
        }
        _HandLeft20 = ImageVector.Builder(
            name = "HandLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, -2f, -0.75f)
                curveToRelative(-0.97f, 0f, -1.79f, 0.32f, -1.98f, 1.12f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.02f, 0.14f)
                curveToRelative(0f, 0.15f, 0.07f, 0.3f, 0.2f, 0.38f)
                lineToRelative(1.3f, 0.99f)
                curveToRelative(1.07f, 0.8f, 2.07f, 1.86f, 2.76f, 2.99f)
                curveToRelative(0.38f, 0.6f, 0.72f, 1.23f, 1.06f, 1.86f)
                curveToRelative(0.36f, 0.68f, 0.59f, 1.02f, 1.68f, 1.02f)
                horizontalLineToRelative(3.05f)
                curveToRelative(0.95f, 0f, 1.31f, -0.53f, 1.95f, -2f)
                curveToRelative(0.64f, -1.47f, 1f, -2.94f, 1f, -3.5f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _HandLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _HandLeft20: ImageVector? = null
