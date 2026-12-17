package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenVerticalScroll24: ImageVector
    get() {
        if (_DualScreenVerticalScroll24 != null) {
            return _DualScreenVerticalScroll24!!
        }
        _DualScreenVerticalScroll24 = ImageVector.Builder(
            name = "DualScreenVerticalScroll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(21.2f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(7.5f, 1.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.13f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveToRelative(-9f, 0f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(3.45f, 7.9f)
                lineToRelative(0.09f, 0.08f)
                lineToRelative(1.71f, 1.75f)
                lineToRelative(1.72f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.14f, 0.96f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-2.25f, 2.3f)
                curveToRelative(-0.27f, 0.26f, -0.7f, 0.29f, -0.99f, 0.07f)
                lineToRelative(-0.08f, -0.08f)
                lineToRelative(-2.26f, -2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -1.12f)
                close()
                moveToRelative(2.34f, -6.17f)
                lineToRelative(2.25f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 1.04f)
                lineTo(16.5f, 8.82f)
                lineToRelative(-1.71f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.08f, -1.05f)
                lineToRelative(2.26f, -2.3f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.07f, 0f)
                close()
            }
        }.build()
        return _DualScreenVerticalScroll24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenVerticalScroll24: ImageVector? = null
