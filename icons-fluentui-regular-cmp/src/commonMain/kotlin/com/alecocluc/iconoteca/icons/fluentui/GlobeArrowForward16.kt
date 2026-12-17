package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeArrowForward16: ImageVector
    get() {
        if (_GlobeArrowForward16 != null) {
            return _GlobeArrowForward16!!
        }
        _GlobeArrowForward16 = ImageVector.Builder(
            name = "GlobeArrowForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 4f, 5.66f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.74f, -1.47f)
                arcTo(5.03f, 5.03f, 0f, false, true, 4f, 11f)
                horizontalLineToRelative(1.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 0f, -4f)
                horizontalLineToRelative(1.74f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -0.07f, 3.5f)
                curveToRelative(0.15f, -0.8f, 0.47f, -1.55f, 0.93f, -2.2f)
                curveToRelative(0.03f, -0.45f, 0.08f, -0.89f, 0.16f, -1.3f)
                horizontalLineToRelative(1.16f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, 6.32f, 0f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                close()
                moveToRelative(6f, -5f)
                curveToRelative(0.37f, 0f, 0.88f, 0.36f, 1.31f, 1.32f)
                curveToRelative(0.1f, 0.2f, 0.18f, 0.43f, 0.26f, 0.68f)
                horizontalLineTo(6.43f)
                curveToRelative(0.08f, -0.25f, 0.16f, -0.47f, 0.26f, -0.68f)
                curveTo(7.12f, 3.36f, 7.63f, 3f, 8f, 3f)
                close()
                moveToRelative(-2.22f, 0.9f)
                curveToRelative(-0.15f, 0.34f, -0.29f, 0.7f, -0.4f, 1.1f)
                horizontalLineTo(4f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 2.04f, -1.6f)
                curveToRelative(-0.1f, 0.16f, -0.18f, 0.33f, -0.26f, 0.5f)
                close()
                moveToRelative(4.18f, -0.5f)
                curveToRelative(0.81f, 0.35f, 1.52f, 0.9f, 2.04f, 1.6f)
                horizontalLineToRelative(-1.38f)
                arcToRelative(7.53f, 7.53f, 0f, false, false, -0.66f, -1.6f)
                close()
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0.9f, -6.4f)
                lineToRelative(0.9f, 0.9f)
                horizontalLineToRelative(-1.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8f, 12.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(12.1f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                close()
            }
        }.build()
        return _GlobeArrowForward16!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeArrowForward16: ImageVector? = null
