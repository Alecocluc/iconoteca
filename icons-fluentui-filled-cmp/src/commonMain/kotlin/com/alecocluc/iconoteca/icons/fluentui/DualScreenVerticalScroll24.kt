package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenVerticalScroll24: ImageVector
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
                moveTo(20.25f, 4f)
                curveTo(21.2f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(-0.09f, 0f, -0.17f, 0f, -0.26f, -0.02f)
                verticalLineTo(4.02f)
                lineTo(13f, 4f)
                horizontalLineToRelative(7.25f)
                close()
                moveTo(11f, 4f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, 0.02f)
                verticalLineToRelative(15.96f)
                lineTo(11f, 20f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineTo(11f)
                close()
                moveToRelative(4.7f, 9.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.04f)
                lineToRelative(0.07f, 0.09f)
                lineToRelative(2.26f, 2.3f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.2f, 0.64f, 0.2f, 0.9f, 0f)
                lineToRelative(0.09f, -0.08f)
                lineToRelative(2.25f, -2.3f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.04f)
                lineToRelative(-0.08f, 0.08f)
                lineToRelative(-1.72f, 1.75f)
                lineToRelative(-1.71f, -1.75f)
                lineToRelative(-0.09f, -0.08f)
                close()
                moveToRelative(2.34f, -6.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.99f, -0.08f)
                lineToRelative(-0.08f, 0.08f)
                lineToRelative(-2.26f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, 1.12f)
                lineToRelative(0.08f, -0.08f)
                lineToRelative(1.71f, -1.75f)
                lineToRelative(1.72f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, -0.96f)
                lineToRelative(-0.07f, -0.09f)
                lineToRelative(-2.25f, -2.3f)
                close()
            }
        }.build()
        return _DualScreenVerticalScroll24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenVerticalScroll24: ImageVector? = null
